"""Run every solution file against its problem's cases.json, in Java and Python.

    python3 tools/run.py                 # everything
    python3 tools/run.py 1 15 146        # some problems (by id)
    python3 tools/run.py --lang java 1   # one language
    python3 tools/run.py --from 1 --to 200

Exit code 1 when any case fails. See docs/cases-format.md for the cases.json keys.
"""

from __future__ import annotations

import argparse
import importlib.util
import json
import math
import subprocess
import sys
import tempfile
import time
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
PROBLEMS = ROOT / "problems"
HARNESS = ROOT / "tools" / "harness"
BUILD = ROOT / "build" / "harness"
EXT = {"java": ".java", "python": ".py"}


# ---------------------------------------------------------------- discovery


def problem_dirs(ids: set[int] | None, lo: int | None, hi: int | None) -> list[Path]:
    out = []
    for d in sorted(PROBLEMS.iterdir()) if PROBLEMS.exists() else []:
        if not (d / "meta.json").exists():
            continue
        pid = int(d.name.split("-")[0])
        if ids and pid not in ids:
            continue
        if lo is not None and pid < lo:
            continue
        if hi is not None and pid > hi:
            continue
        out.append(d)
    return out


def load(d: Path) -> tuple[dict, dict]:
    return json.loads((d / "meta.json").read_text()), json.loads((d / "cases.json").read_text())


def build_jobs(d: Path, lang: str) -> list[dict]:
    meta, cases = load(d)
    sig = meta["signature"]
    design = "classname" in sig
    jobs = []
    for f in sorted((d / lang).glob("*" + EXT[lang])) if (d / lang).exists() else []:
        if f.name.startswith("_"):
            continue
        approach = f.stem
        picked = [c for c in cases["cases"] if approach not in c.get("skip", [])]
        job = {
            "id": f"{d.name}/{lang}/{approach}",
            "file": str(f),
            "kind": "design" if design else "function",
            "name": sig["classname"] if design else sig["name"],
            "cases": [{k: c[k] for k in ("args", "ops") if k in c} for c in picked],
            "timeout_ms": cases.get("timeout_ms", 10000),
            "_dir": str(d),
            "_picked": picked,
        }
        if design:
            job["ctor_params"] = [p["type"] for p in sig.get("constructor", {}).get("params", [])]
            job["methods"] = {m["name"]: [p["type"] for p in m.get("params", [])] for m in sig.get("methods", [])}
        else:
            job["params"] = [p["type"] for p in sig.get("params", [])]
        if (d / "java" / "_support.java").exists():
            job["support"] = str(d / "java" / "_support.java")
        if (d / "python" / "_support.py").exists():
            job["support_py"] = str(d / "python" / "_support.py")
        if (d / "java" / "_adapter.java").exists():
            job["adapter"] = str(d / "java" / "_adapter.java")
        if (d / "python" / "_adapter.py").exists():
            job["adapter_py"] = str(d / "python" / "_adapter.py")
        jobs.append(job)
    return jobs


# ---------------------------------------------------------------- comparison


def floats_close(a, b) -> bool:
    if isinstance(a, (int, float)) and isinstance(b, (int, float)) and not isinstance(a, bool):
        return math.isclose(a, b, rel_tol=1e-5, abs_tol=1e-5)
    if isinstance(a, list) and isinstance(b, list) and len(a) == len(b):
        return all(floats_close(x, y) for x, y in zip(a, b))
    return a == b


def canon(v):
    return json.dumps(v, sort_keys=True)


def unordered(v, deep: bool):
    if not isinstance(v, list):
        return v
    items = [unordered(x, deep) if deep else x for x in v]
    return sorted(items, key=canon)


def same(check: str, expected, actual) -> bool:
    if check == "exact":
        return expected == actual
    if check == "float":
        return floats_close(expected, actual)
    if check == "any_order":
        return unordered(expected, False) == unordered(actual, False)
    if check == "any_order_deep":
        return unordered(expected, True) == unordered(actual, True)
    raise ValueError(f"unknown check {check!r}")


def load_custom(d: Path):
    spec = importlib.util.spec_from_file_location("check_" + d.name.replace("-", "_"), d / "check.py")
    mod = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(mod)
    return mod.check


def pick_result(cases: dict, sig: dict, res: dict):
    """Which value of the run is the answer: the return value, an argument changed in place, or a prefix of one."""
    mode = cases.get("result")
    if mode is None:
        ret = sig.get("return", {}).get("type", "")
        if ret == "void" and "classname" not in sig:
            mode = f"arg:{sig.get('output', {}).get('paramindex', 0)}"
        else:
            mode = "return"
    if mode == "return":
        # an empty list or tree is null in Java and None in Python; LeetCode prints it as []
        if res["value"] is None and sig.get("return", {}).get("type") in ("ListNode", "TreeNode"):
            return []
        return res["value"]
    if mode.startswith("arg:"):
        idx = int(mode[4:])
        value = res["args"][idx]
        params = sig.get("params", [])
        if value is None and idx < len(params) and params[idx]["type"] in ("ListNode", "TreeNode"):
            return []  # an empty list or tree
        return value
    if mode.startswith("prefix:"):  # the return value k and the first k items of that argument
        k = res["value"]
        return {"k": k, "items": res["args"][int(mode[7:])][:k]}
    raise ValueError(f"unknown result mode {mode!r}")


def judge(job: dict, out: dict) -> list[str]:
    d = Path(job["_dir"])
    meta, cases = load(d)
    fails = []
    if "compile_error" in out:
        return [f"{job['id']}: does not compile/load: {out['compile_error'][:600]}"]
    check = cases.get("check", "exact")
    custom = load_custom(d) if check == "custom" else None
    for c, res in zip(job["_picked"], out["results"]):
        label = f"{job['id']} [{c.get('name', '?')}]"
        if res.get("timeout"):
            fails.append(f"{label}: timeout after {job['timeout_ms']} ms")
            continue
        if "error" in res:
            fails.append(f"{label}: {res['error'][:300]}")
            continue
        if "adapter" in job or "adapter_py" in job:
            actual = res["value"]  # an adapter returns the answer itself, whatever the method's signature
        else:
            actual = pick_result(cases, meta["signature"], res)
        if custom:
            ok = bool(custom(c.get("args"), c.get("expected"), actual))
        elif "accept" in c:
            ok = any(same(check, e, actual) for e in c["accept"])
        else:
            ok = same(check, c["expected"], actual)
        if not ok:
            want = c.get("expected", c.get("accept"))
            fails.append(f"{label}: expected {canon(want)[:200]} got {canon(actual)[:200]}")
    return fails


# ---------------------------------------------------------------- running


def compile_harness() -> None:
    src = HARNESS / "Harness.java"
    stamp = BUILD / "Harness.class"
    if stamp.exists() and stamp.stat().st_mtime >= src.stat().st_mtime:
        return
    BUILD.mkdir(parents=True, exist_ok=True)
    subprocess.run(["javac", "-nowarn", "-d", str(BUILD), str(src)], check=True)


def run_lang(lang: str, jobs: list[dict]) -> tuple[int, int, list[str]]:
    if not jobs:
        return 0, 0, []
    with tempfile.NamedTemporaryFile("w", suffix=".json", delete=False) as fh:
        json.dump([{k: v for k, v in j.items() if not k.startswith("_")} for j in jobs], fh)
        path = fh.name
    if lang == "java":
        compile_harness()
        cmd = ["java", "-Xss512m", "-cp", str(BUILD), "Harness", path]
    else:
        cmd = [sys.executable, str(HARNESS / "py_harness.py"), path]
    proc = subprocess.run(cmd, capture_output=True, text=True)
    outs = {}
    for line in proc.stdout.splitlines():
        try:
            o = json.loads(line)
            outs[o["id"]] = o
        except json.JSONDecodeError:
            pass
    fails, ncases = [], 0
    for job in jobs:
        ncases += len(job["cases"])
        if job["id"] not in outs:
            fails.append(f"{job['id']}: the harness gave no result ({proc.stderr.strip()[-300:]})")
            continue
        fails += judge(job, outs[job["id"]])
    Path(path).unlink(missing_ok=True)
    return len(jobs), ncases, fails


def main() -> int:
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("ids", nargs="*", type=int)
    ap.add_argument("--lang", choices=["java", "python"])
    ap.add_argument("--from", dest="lo", type=int)
    ap.add_argument("--to", dest="hi", type=int)
    args = ap.parse_args()
    dirs = problem_dirs(set(args.ids) or None, args.lo, args.hi)
    bad = 0
    for lang in [args.lang] if args.lang else ["java", "python"]:
        t0 = time.time()
        jobs = [j for d in dirs for j in build_jobs(d, lang)]
        nfiles, ncases, fails = run_lang(lang, jobs)
        for f in fails:
            print("FAIL " + f)
        bad += len(fails)
        print(f"{lang}: {len(dirs)} problems, {nfiles} files, {ncases} cases, {len(fails)} failed ({time.time() - t0:.1f} s)")
    return 1 if bad else 0


if __name__ == "__main__":
    sys.exit(main())

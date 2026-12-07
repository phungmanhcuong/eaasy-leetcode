"""Plant each recipe's bug in its solution file, run the problem's cases, and record which cases catch it.

    python3 tools/check_recipes.py       # writes docs/data/recipes-caught.json; exit 1 if a bug is not caught

For every recipe in docs/data/recipes.json:
1. the clean file must pass all its cases (Python runner);
2. the `old` text is replaced by `new` (it must occur exactly once), and the cases run again;
3. the file is always put back as it was.
A recipe passes when step 1 has no failure and step 2 has at least one. The names of the failing cases are what
docs/recipes.md shows under "Caught by".
"""

from __future__ import annotations

import json
import re
import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
RECIPES = ROOT / "docs" / "data" / "recipes.json"
CAUGHT = ROOT / "docs" / "data" / "recipes-caught.json"


def problem_dir(pid: int) -> Path:
    return next((ROOT / "problems").glob(f"{pid:04d}-*"))


def failing_cases(pid: int, file: str) -> list[str]:
    """Case names that fail for this one solution file (Python)."""
    out = subprocess.run([sys.executable, str(ROOT / "tools" / "run.py"), "--lang", "python", str(pid)],
                         capture_output=True, text=True).stdout
    stem = Path(file).stem
    names = []
    for line in out.splitlines():
        if line.startswith("FAIL ") and stem in line.split(":")[0]:
            m = re.search(r"\[(.*?)\]", line)
            names.append(m.group(1) if m else line[5:120])
    return names


def main() -> int:
    recipes = json.loads(RECIPES.read_text())
    result, bad = {}, 0
    for r in recipes:
        path = problem_dir(r["problem"]) / r["file"]
        original = path.read_text()
        if original.count(r["old"]) != 1:
            print(f"{r['key']}: the old text occurs {original.count(r['old'])} times in {path.relative_to(ROOT)}")
            bad += 1
            continue
        clean = failing_cases(r["problem"], r["file"])
        try:
            path.write_text(original.replace(r["old"], r["new"]))
            caught = failing_cases(r["problem"], r["file"])
        finally:
            path.write_text(original)
        ok = not clean and bool(caught)
        bad += not ok
        result[r["key"]] = caught
        state = "caught" if ok else ("CLEAN FILE FAILS" if clean else "NOT CAUGHT")
        print(f"{r['key']:<20} {r['problem']:>5} {state}: {len(caught)} case(s) {caught[:3]}")
    CAUGHT.write_text(json.dumps(result, indent=1, ensure_ascii=False) + "\n")
    print(f"recipes: {len(recipes)}, not caught or broken: {bad}")
    return 1 if bad else 0


if __name__ == "__main__":
    sys.exit(main())

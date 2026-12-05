"""Build a review prompt for some problems: the code of every approach in both languages, with the claimed
complexity, and the questions a reviewer should answer.

    python3 tools/review_packet.py 1 2 3 > packet.md
    python3 tools/review_packet.py --mutations planted.json 1 2 3 > packet.md

The reviewer can be a person or a model. `--mutations` takes a JSON list of
{"id": 3, "path": "python/window_last_seen.py", "old": "...", "new": "..."}: each replaces text in the packet only
(never in the repository). Planting known-wrong code this way measures how many errors a reviewer catches.
"""

from __future__ import annotations

import argparse
import json
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(Path(__file__).parent))
import new_problem  # noqa: E402

PROMPT = """You are reviewing solutions to LeetCode problems. For each problem below you get its number and title and,
for each approach, the claimed time and space complexity and the code in Java and in Python. Each file is submitted
to LeetCode exactly as shown (LeetCode supplies the usual imports, ListNode and TreeNode).

Check every file against the real LeetCode problem with that number, including its constraints. Look for:
1. WRONG: an input within the constraints for which the code returns a wrong answer, throws, or never ends.
2. SLOW: the code would exceed LeetCode's time limit, or the claimed complexity is wrong.
3. MISSING: an important standard approach for this problem that is not in the list.

Rules for your answer:
- Report only what you are confident about after tracing the code. Do not report style.
- For every WRONG finding give ONE concrete input (as LeetCode writes it), the expected output, and what the code
  returns instead. A finding without a concrete input will be discarded.
- Answer with one table, one row per finding, and nothing else after it:
  | problem | file | kind | input | expected | actual | reason (one sentence) |
- If a problem has no findings, do not list it. End with the line: CHECKED <number of files you examined>.
"""


def packet(ids: list[int], mutations: list[dict]) -> str:
    rows = {r["id"]: r for r in json.loads(new_problem.DATA.read_text())}
    used = [False] * len(mutations)
    out = [PROMPT]
    for pid in ids:
        d = new_problem.folder(rows[pid])
        meta = json.loads((d / "meta.json").read_text())
        out.append(f"\n# Problem {pid}. {meta['title']} ({meta['difficulty']})\n")
        for a in meta["approaches"]:
            slow = "; kept as a slow reference, known to exceed the time limit" if a.get("judge") == "slow" else ""
            out.append(f"\n## Approach: {a['name']} (claimed time {a['time']}, space {a['space']}{slow})\n")
            for lang, ext in (("java", ".java"), ("python", ".py")):
                rel = f"{lang}/{a['file']}{ext}"
                code = (d / rel).read_text().rstrip()
                for k, m in enumerate(mutations):
                    if m["id"] == pid and m["path"] == rel:
                        if m["old"] not in code:
                            raise SystemExit(f"mutation {k} does not apply to problem {pid} {rel}")
                        code = code.replace(m["old"], m["new"], 1)
                        used[k] = True
                out.append(f"\nFile `{pid}/{rel}`:\n```{lang}\n{code}\n```\n")
    stray = [k for k, m in enumerate(mutations) if m["id"] in ids and not used[k]]
    if stray:
        raise SystemExit(f"mutations not applied: {stray}")
    return "".join(out)


def main() -> None:
    ap = argparse.ArgumentParser()
    ap.add_argument("ids", nargs="+", type=int)
    ap.add_argument("--mutations")
    args = ap.parse_args()
    mutations = json.loads(Path(args.mutations).read_text()) if args.mutations else []
    sys.stdout.write(packet(args.ids, mutations))


if __name__ == "__main__":
    main()

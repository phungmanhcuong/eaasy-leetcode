"""Create the folder of a problem with its meta.json filled from tools/data/problems.json.

    python3 tools/new_problem.py 1 2 3
    python3 tools/new_problem.py --from 1 --to 200     # every free algorithm problem in the range

Existing folders are left alone.
"""

from __future__ import annotations

import argparse
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
DATA = ROOT / "tools" / "data" / "problems.json"


def folder(row: dict) -> Path:
    return ROOT / "problems" / f"{row['id']:04d}-{row['slug']}"


def covered(row: dict) -> bool:
    return not row["paid"] and row["category"] == "Algorithms"


def create(row: dict) -> bool:
    d = folder(row)
    if (d / "meta.json").exists():
        return False
    (d / "java").mkdir(parents=True, exist_ok=True)
    (d / "python").mkdir(parents=True, exist_ok=True)
    meta = {
        "id": row["id"],
        "slug": row["slug"],
        "title": row["title"],
        "difficulty": row["difficulty"],
        "topics": row["topics"],
        "patterns": [],
        "signature": row["meta"],
        "approaches": [],
    }
    (d / "meta.json").write_text(json.dumps(meta, indent=2, ensure_ascii=False) + "\n")
    return True


def main() -> None:
    ap = argparse.ArgumentParser()
    ap.add_argument("ids", nargs="*", type=int)
    ap.add_argument("--from", dest="lo", type=int)
    ap.add_argument("--to", dest="hi", type=int)
    args = ap.parse_args()
    rows = json.loads(DATA.read_text())
    made = 0
    for row in rows:
        by_id = row["id"] in args.ids
        by_range = args.lo is not None and args.hi is not None and args.lo <= row["id"] <= args.hi and covered(row)
        if by_id or by_range:
            if create(row):
                made += 1
                print(folder(row).name)
    print(f"created {made}")


if __name__ == "__main__":
    main()

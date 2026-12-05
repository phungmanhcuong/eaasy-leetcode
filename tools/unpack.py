"""Split a bundle file into problem files.

A bundle is plain text. A line `@@@ <id> <relative path>` starts a file of that problem; the lines up to the next
marker are its content. `@@@ <id> meta` holds a JSON object merged into the problem's meta.json (patterns,
approaches). The problem folder is created from tools/data/problems.json when it does not exist yet.

    python3 tools/unpack.py bundle.txt
"""

from __future__ import annotations

import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
import new_problem  # noqa: E402

ROWS = {r["id"]: r for r in json.loads(new_problem.DATA.read_text())}


def write(pid: int, rel: str, text: str) -> None:
    row = ROWS[pid]
    new_problem.create(row)
    d = new_problem.folder(row)
    text = text.strip("\n") + "\n"
    if rel == "meta":
        meta = json.loads((d / "meta.json").read_text())
        meta.update(json.loads(text))
        (d / "meta.json").write_text(json.dumps(meta, indent=2, ensure_ascii=False) + "\n")
        return
    if rel.endswith(".json"):
        json.loads(text)  # fail here, with the file name, rather than in the runner
    path = d / rel
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(text)


def main() -> None:
    files = 0
    pids: set[int] = set()
    for bundle in sys.argv[1:]:
        cur: tuple[int, str] | None = None
        buf: list[str] = []
        for line in Path(bundle).read_text().splitlines():
            if line.startswith("@@@ "):
                if cur:
                    write(cur[0], cur[1], "\n".join(buf))
                    files += 1
                _, pid, rel = line.split(maxsplit=2)
                cur = (int(pid), rel.strip())
                pids.add(int(pid))
                buf = []
            else:
                buf.append(line)
        if cur:
            try:
                write(cur[0], cur[1], "\n".join(buf))
            except json.JSONDecodeError as exc:
                raise SystemExit(f"{bundle}: problem {cur[0]} {cur[1]}: {exc}") from exc
            files += 1
    print(f"{files} files into {len(pids)} problems")


if __name__ == "__main__":
    main()

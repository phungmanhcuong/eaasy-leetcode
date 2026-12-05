"""Fetch the public LeetCode problem list into tools/data/problems.json.

Reads only public data (id, title, slug, difficulty, paid flag, category, topics, method signature).
No login is used. Run:  python3 tools/fetch_meta.py
"""

from __future__ import annotations

import json
import time
import urllib.request
from pathlib import Path

URL = "https://leetcode.com/graphql"
OUT = Path(__file__).parent / "data" / "problems.json"
QUERY = """
query q($categorySlug: String, $limit: Int, $skip: Int, $filters: QuestionListFilterInput) {
  problemsetQuestionList: questionList(categorySlug: $categorySlug, limit: $limit, skip: $skip, filters: $filters) {
    total: totalNum
    questions: data {
      id: questionFrontendId
      title
      slug: titleSlug
      difficulty
      paid: isPaidOnly
      category: categoryTitle
      topicTags { slug }
      metaData
    }
  }
}
"""
HEADERS = {
    "Content-Type": "application/json",
    "Referer": "https://leetcode.com/problemset/",
    "User-Agent": "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 "
    "(KHTML, like Gecko) Chrome/131.0 Safari/537.36",
}
PAGE = 100


def fetch_page(skip: int) -> dict:
    body = json.dumps(
        {"query": QUERY, "variables": {"categorySlug": "", "skip": skip, "limit": PAGE, "filters": {}}}
    ).encode()
    last: Exception | None = None
    for attempt in range(4):
        try:
            req = urllib.request.Request(URL, data=body, headers=HEADERS)
            with urllib.request.urlopen(req, timeout=60) as resp:
                return json.load(resp)["data"]["problemsetQuestionList"]
        except Exception as exc:  # network or rate limit: wait and retry
            last = exc
            time.sleep(5 * (attempt + 1))
    raise RuntimeError(f"page at skip={skip} failed: {last}")


def clean(q: dict) -> dict:
    try:
        meta = json.loads(q["metaData"]) if q["metaData"] else {}
    except json.JSONDecodeError:
        meta = {}
    return {
        "id": int(q["id"]),
        "title": q["title"],
        "slug": q["slug"],
        "difficulty": q["difficulty"],
        "paid": q["paid"],
        "category": q["category"],
        "topics": [t["slug"] for t in q["topicTags"]],
        "meta": meta,
    }


def main() -> None:
    first = fetch_page(0)
    total = first["total"]
    rows = [clean(q) for q in first["questions"]]
    for skip in range(PAGE, total, PAGE):
        rows += [clean(q) for q in fetch_page(skip)["questions"]]
        time.sleep(0.5)
    rows.sort(key=lambda r: r["id"])
    OUT.parent.mkdir(parents=True, exist_ok=True)
    OUT.write_text(json.dumps(rows, indent=1, ensure_ascii=False) + "\n")
    free = [r for r in rows if not r["paid"]]
    print(f"total={len(rows)} (site says {total}) free={len(free)} paid={len(rows) - len(free)}")


if __name__ == "__main__":
    main()

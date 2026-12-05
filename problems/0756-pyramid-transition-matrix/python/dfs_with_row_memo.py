class Solution:
    def pyramidTransition(self, bottom: str, allowed: List[str]) -> bool:
        tops = defaultdict(list)  # (left, right) -> letters allowed on top of them
        for left, right, top in allowed:
            tops[left, right].append(top)

        def next_rows(row: str, i: int, prefix: str):
            """All rows that can stand on `row`, generated letter by letter."""
            if i == len(row) - 1:
                yield prefix
                return
            for c in tops[row[i], row[i + 1]]:
                yield from next_rows(row, i + 1, prefix + c)

        @cache
        def solve(row: str) -> bool:
            """Can a pyramid be completed on top of this row?"""
            if len(row) == 1:
                return True
            return any(solve(nxt) for nxt in next_rows(row, 0, ""))

        return solve(bottom)

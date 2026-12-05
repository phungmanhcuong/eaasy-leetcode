class Solution:
    def rangeAddQueries(self, n: int, queries: List[List[int]]) -> List[List[int]]:
        diff = [[0] * (n + 1) for _ in range(n)]  # per row: +1 where an add starts, -1 just after it ends
        for r1, c1, r2, c2 in queries:
            for r in range(r1, r2 + 1):
                diff[r][c1] += 1
                diff[r][c2 + 1] -= 1
        return [list(accumulate(row[:n])) for row in diff]

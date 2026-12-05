class Solution:
    def differenceOfDistinctValues(self, grid: List[List[int]]) -> List[List[int]]:
        m, n = len(grid), len(grid[0])
        res = [[0] * n for _ in range(m)]
        for r in range(m):
            for c in range(n):
                before = {grid[r - k][c - k] for k in range(1, min(r, c) + 1)}  # above-left
                after = {grid[r + k][c + k] for k in range(1, min(m - r, n - c))}  # below-right
                res[r][c] = abs(len(before) - len(after))
        return res

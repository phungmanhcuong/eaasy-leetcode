class Solution:
    def minAbsDiff(self, grid: List[List[int]], k: int) -> List[List[int]]:
        m, n = len(grid), len(grid[0])
        res = []
        for i in range(m - k + 1):
            row = []
            for j in range(n - k + 1):
                vals = sorted({grid[a][b] for a in range(i, i + k) for b in range(j, j + k)})  # different values
                row.append(min((y - x for x, y in zip(vals, vals[1:])), default=0))
            res.append(row)
        return res

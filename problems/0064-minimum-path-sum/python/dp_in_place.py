class Solution:
    def minPathSum(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        for r in range(m):
            for c in range(n):
                if r == 0 and c == 0:
                    continue
                above = grid[r - 1][c] if r > 0 else inf
                left = grid[r][c - 1] if c > 0 else inf
                grid[r][c] += min(above, left)
        return grid[m - 1][n - 1]

class Solution:
    def satisfiesConditions(self, grid: List[List[int]]) -> bool:
        m, n = len(grid), len(grid[0])
        same_down = all(grid[i][j] == grid[i + 1][j] for i in range(m - 1) for j in range(n))
        differ_right = all(grid[i][j] != grid[i][j + 1] for i in range(m) for j in range(n - 1))
        return same_down and differ_right

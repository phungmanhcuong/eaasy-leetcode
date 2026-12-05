class Solution:
    def minFlips(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        row_cost = sum(row[j] != row[n - 1 - j] for row in grid for j in range(n // 2))  # one flip per pair
        col_cost = sum(grid[i][j] != grid[m - 1 - i][j] for j in range(n) for i in range(m // 2))
        return min(row_cost, col_cost)

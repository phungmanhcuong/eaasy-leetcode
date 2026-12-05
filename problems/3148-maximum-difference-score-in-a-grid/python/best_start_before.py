class Solution:
    def maxScore(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        low = [[inf] * n for _ in range(m)]  # smallest value in the block from (0, 0) to (i, j)
        best = -inf
        for i in range(m):
            for j in range(n):
                before = min(low[i - 1][j] if i else inf, low[i][j - 1] if j else inf)  # smallest possible start
                if before < inf:
                    best = max(best, grid[i][j] - before)
                low[i][j] = min(grid[i][j], before)
        return best

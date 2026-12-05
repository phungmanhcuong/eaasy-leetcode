class Solution:
    def matrixScore(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        best = 0
        for rows in range(1 << m):  # bit r set: row r is flipped
            score = 0
            for c in range(n):
                ones = sum(grid[r][c] ^ (rows >> r & 1) for r in range(m))
                score += max(ones, m - ones) << (n - 1 - c)  # the best choice for this column
            best = max(best, score)
        return best

class Solution:
    def maxPathScore(self, grid: List[List[int]], k: int) -> int:
        m, n = len(grid), len(grid[0])
        cap = min(k, m + n)  # a path never spends more than its cell count
        prev = [[-1] * (cap + 1) for _ in range(n)]  # previous row: best score with exactly c spent
        for i in range(m):
            cur = [[-1] * (cap + 1) for _ in range(n)]
            for j in range(n):
                v = grid[i][j]
                cost = 0 if v == 0 else 1
                for c in range(cost, cap + 1):
                    if i == 0 and j == 0:
                        before = 0 if c == cost else -1  # the start
                    else:
                        before = max(prev[j][c - cost] if i else -1, cur[j - 1][c - cost] if j else -1)
                    if before >= 0:
                        cur[j][c] = before + v
            prev = cur
        return max(prev[n - 1])

class Solution:
    def minCost(self, grid: List[List[int]], k: int) -> int:
        m, n = len(grid), len(grid[0])
        if m == 1 and n == 1:
            return grid[0][0]
        dirs = [(0, 1), (1, 0), (0, -1), (-1, 0)]  # right, down, left, up
        prev = None  # best for t - 1 turns
        answer = inf
        for t in range(k + 1):
            cur = [[[inf] * n for _ in range(m)] for _ in range(4)]
            turn_from = None
            if t > 0:  # best of the other three directions at each cell, for every direction d
                turn_from = [[[min(prev[d2][r][c] for d2 in range(4) if d2 != d) for c in range(n)] for r in range(m)]
                             for d in range(4)]
            for d, (dr, dc) in enumerate(dirs):
                rows = range(m) if dr >= 0 else range(m - 1, -1, -1)
                cols = range(n) if dc >= 0 else range(n - 1, -1, -1)
                layer = cur[d]
                for r in rows:  # the cell behind comes first
                    for c in cols:
                        pr, pc = r - dr, c - dc
                        if not (0 <= pr < m and 0 <= pc < n):
                            continue
                        best = layer[pr][pc]  # keep going straight
                        if t == 0 and pr == 0 and pc == 0:
                            best = min(best, grid[0][0])  # the first move of the path
                        if t > 0:
                            best = min(best, turn_from[d][pr][pc])  # turn at the previous cell
                        if best < inf:
                            layer[r][c] = best + grid[r][c]
                answer = min(answer, layer[m - 1][n - 1])
            prev = cur
        return -1 if answer == inf else answer

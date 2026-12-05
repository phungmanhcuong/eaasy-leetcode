class Solution:
    def minCost(self, grid: List[List[int]], k: int) -> int:
        m, n = len(grid), len(grid[0])
        cells = sorted(((i, j) for i in range(m) for j in range(n)), key=lambda c: -grid[c[0]][c[1]])  # largest first

        def walk(start):
            """Right/down moves on top of the given starting costs (or from (0, 0) only)."""
            best = [[inf] * n for _ in range(m)]
            for i in range(m):
                for j in range(n):
                    v = (0 if i == j == 0 else inf) if start is None else start[i][j]
                    if i:
                        v = min(v, best[i - 1][j] + grid[i][j])  # pay the cell you enter
                    if j:
                        v = min(v, best[i][j - 1] + grid[i][j])
                    best[i][j] = v
            return best

        best = walk(None)  # no teleports yet
        for _ in range(k):
            tele = [[inf] * n for _ in range(m)]  # best cost of any cell with an equal or larger value
            run, idx = inf, 0
            while idx < len(cells):
                v = grid[cells[idx][0]][cells[idx][1]]
                end = idx
                while end < len(cells) and grid[cells[end][0]][cells[end][1]] == v:
                    run = min(run, best[cells[end][0]][cells[end][1]])  # equal values can reach each other
                    end += 1
                for i, j in cells[idx:end]:
                    tele[i][j] = run
                idx = end
            best = walk(tele)
        return best[m - 1][n - 1]

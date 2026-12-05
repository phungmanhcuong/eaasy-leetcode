class Solution:
    def lenOfVDiagonal(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        dirs = [(1, 1), (1, -1), (-1, -1), (-1, 1)]  # clockwise order

        def fill(d: int, turn_table):
            """Pattern length from each cell in direction d; with turn_table, one clockwise turn is allowed."""
            di, dj = dirs[d]
            ti, tj = dirs[(d + 1) % 4]
            t = [[1] * n for _ in range(m)]
            rows = range(m - 1, -1, -1) if di == 1 else range(m)  # the next row is always done first
            for i in rows:
                for j in range(n):
                    want = 0 if grid[i][j] == 2 else 2  # the value the next cell must have
                    a, b = i + di, j + dj
                    if 0 <= a < m and 0 <= b < n and grid[a][b] == want:
                        t[i][j] = 1 + t[a][b]  # keep going straight
                    if turn_table is not None:
                        a, b = i + ti, j + tj
                        if 0 <= a < m and 0 <= b < n and grid[a][b] == want:
                            t[i][j] = max(t[i][j], 1 + turn_table[a][b])  # turn here, then straight
            return t

        straight = [fill(d, None) for d in range(4)]
        turn = [fill(d, straight[(d + 1) % 4]) for d in range(4)]
        return max((turn[d][i][j] for i in range(m) for j in range(n) if grid[i][j] == 1 for d in range(4)),
                   default=0)

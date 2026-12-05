class Solution:
    def maxTrailingZeros(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])

        def count(x: int, p: int) -> int:
            k = 0
            while x % p == 0:
                x //= p
                k += 1
            return k

        row = [[(0, 0)] * (n + 1) for _ in range(m)]  # prefix (twos, fives) along each row
        col = [[(0, 0)] * n for _ in range(m + 1)]  # prefix (twos, fives) down each column
        for r in range(m):
            for c in range(n):
                t, f = count(grid[r][c], 2), count(grid[r][c], 5)
                row[r][c + 1] = (row[r][c][0] + t, row[r][c][1] + f)
                col[r + 1][c] = (col[r][c][0] + t, col[r][c][1] + f)

        def diff(a, b):
            return (a[0] - b[0], a[1] - b[1])

        best = 0
        for r in range(m):
            for c in range(n):
                up, down = col[r + 1][c], diff(col[m][c], col[r][c])  # include the corner
                left, right = row[r][c], diff(row[r][n], row[r][c + 1])  # exclude the corner
                for v in (up, down):
                    for h in (left, right):
                        best = max(best, min(v[0] + h[0], v[1] + h[1]))
        return best

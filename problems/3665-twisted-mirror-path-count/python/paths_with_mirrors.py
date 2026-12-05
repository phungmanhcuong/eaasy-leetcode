class Solution:
    def uniquePaths(self, grid: List[List[int]]) -> int:
        mod = 10**9 + 7
        m, n = len(grid), len(grid[0])
        from_left = [[0] * n for _ in range(m)]  # paths arriving here moving right
        from_top = [[0] * n for _ in range(m)]  # paths arriving here moving down
        from_left[0][0] = 1  # the start counts once
        for i in range(m):
            for j in range(n):
                r, d = from_left[i][j], from_top[i][j]
                if grid[i][j] == 1 and (i, j) != (0, 0):
                    go_right, go_down = d, r  # a mirror turns you
                else:
                    go_right = go_down = (r + d) % mod
                if j + 1 < n:
                    from_left[i][j + 1] = (from_left[i][j + 1] + go_right) % mod
                if i + 1 < m:
                    from_top[i + 1][j] = (from_top[i + 1][j] + go_down) % mod
        return (from_left[m - 1][n - 1] + from_top[m - 1][n - 1]) % mod

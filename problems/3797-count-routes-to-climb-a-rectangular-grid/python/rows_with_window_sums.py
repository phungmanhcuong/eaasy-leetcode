class Solution:
    def numberOfRoutes(self, grid: List[str], d: int) -> int:
        mod = 10**9 + 7
        n, m = len(grid), len(grid[0])
        up = isqrt(d * d - 1)  # largest column shift when moving one row up

        def prefix(a):
            p = [0]
            for v in a:
                p.append((p[-1] + v) % mod)
            return p

        def window(p, lo: int, hi: int) -> int:  # sum of a[lo .. hi], clipped to the row
            lo, hi = max(lo, 0), min(hi, m - 1)
            return (p[hi + 1] - p[lo]) % mod if lo <= hi else 0

        arrive = [1 if c == "." else 0 for c in grid[n - 1]]  # any open bottom cell is a start
        for r in range(n - 1, -1, -1):
            pre = prefix(arrive)
            ready = [0] * m  # routes standing here, free to go up (or to stop in the top row)
            for j in range(m):
                if grid[r][j] == ".":
                    side = window(pre, j - d, j + d) - arrive[j]  # one sideways move from another cell
                    ready[j] = (arrive[j] + side) % mod
            if r == 0:
                return sum(ready) % mod
            pr = prefix(ready)
            arrive = [window(pr, j - up, j + up) if grid[r - 1][j] == "." else 0 for j in range(m)]  # one move up

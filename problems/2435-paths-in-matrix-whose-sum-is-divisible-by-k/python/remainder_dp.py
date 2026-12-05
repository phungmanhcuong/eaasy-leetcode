class Solution:
    def numberOfPaths(self, grid: List[List[int]], k: int) -> int:
        mod = 1_000_000_007
        n = len(grid[0])
        ways = [[0] * k for _ in range(n)]  # ways[c][r]: paths to (row, c) with sum % k == r
        for row, values in enumerate(grid):
            for c, value in enumerate(values):
                v = value % k
                here = [0] * k
                if row == 0 and c == 0:
                    here[v] = 1
                else:
                    for r in range(k):
                        came = (ways[c][r] if row else 0) + (ways[c - 1][r] if c else 0)  # above + left
                        here[(r + v) % k] = (here[(r + v) % k] + came) % mod
                ways[c] = here
        return ways[n - 1][0]

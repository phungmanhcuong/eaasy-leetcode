class Solution:
    def countPathsWithXorValue(self, grid: List[List[int]], k: int) -> int:
        mod = 10**9 + 7
        m, n = len(grid), len(grid[0])
        ways = [[[0] * 16 for _ in range(n)] for _ in range(m)]  # ways[i][j][x]: paths with XOR x
        ways[0][0][grid[0][0]] = 1
        for i in range(m):
            for j in range(n):
                for x in range(16):
                    came = (ways[i - 1][j][x] if i else 0) + (ways[i][j - 1][x] if j else 0)
                    if came:
                        nx = x ^ grid[i][j]
                        ways[i][j][nx] = (ways[i][j][nx] + came) % mod
        return ways[m - 1][n - 1][k]

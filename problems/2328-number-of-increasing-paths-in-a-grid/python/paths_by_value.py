class Solution:
    def countPaths(self, grid: List[List[int]]) -> int:
        mod = 1_000_000_007
        m, n = len(grid), len(grid[0])
        paths = [[0] * n for _ in range(m)]  # increasing paths that end at each cell
        total = 0
        for r, c in sorted(((r, c) for r in range(m) for c in range(n)), key=lambda p: grid[p[0]][p[1]]):
            p = 1  # the path made of this cell alone
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < m and 0 <= nc < n and grid[nr][nc] < grid[r][c]:
                    p += paths[nr][nc]  # extend every path ending at a smaller neighbour
            paths[r][c] = p % mod
            total += paths[r][c]
        return total % mod

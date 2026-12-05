class Solution:
    def countPyramids(self, grid: List[List[int]]) -> int:
        def count(g: List[List[int]]) -> int:
            """Pyramids with the top cell above the base."""
            m, n = len(g), len(g[0])
            h = [[0] * n for _ in range(m)]  # h[r][c]: tallest pyramid with its top at (r, c)
            total = 0
            for r in range(m - 1, -1, -1):
                for c in range(n):
                    if g[r][c]:
                        if r == m - 1 or c == 0 or c == n - 1:
                            h[r][c] = 1  # only a single cell fits here
                        else:
                            h[r][c] = 1 + min(h[r + 1][c - 1], h[r + 1][c], h[r + 1][c + 1])
                        total += h[r][c] - 1  # heights 2..h all count
            return total

        return count(grid) + count(grid[::-1])  # upside-down pyramids are pyramids of the flipped grid

class Solution:
    def getMaximumGold(self, grid: List[List[int]]) -> int:
        g = [row[:] for row in grid]
        rows, cols = len(g), len(g[0])

        def collect(r: int, c: int) -> int:
            """Most gold on a path that starts at (r, c) and uses only cells not on the current path."""
            if not (0 <= r < rows and 0 <= c < cols) or g[r][c] == 0:
                return 0
            gold = g[r][c]
            g[r][c] = 0  # on the path: may not be entered again
            rest = max(collect(r + 1, c), collect(r - 1, c), collect(r, c + 1), collect(r, c - 1))
            g[r][c] = gold  # back off: free again for other paths
            return gold + rest

        return max(collect(r, c) for r in range(rows) for c in range(cols))  # any gold cell may be the start

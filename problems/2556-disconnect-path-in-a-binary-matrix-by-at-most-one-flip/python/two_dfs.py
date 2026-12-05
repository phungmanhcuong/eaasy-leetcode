class Solution:
    def isPossibleToCutPath(self, grid: List[List[int]]) -> bool:
        import sys

        sys.setrecursionlimit(10000)
        g = [row[:] for row in grid]
        m, n = len(g), len(g[0])

        def path(r: int, c: int) -> bool:
            """Looks for a path to the end, moving down or right, erasing every cell it tries."""
            if r == m - 1 and c == n - 1:
                return True
            g[r][c] = 0  # never use this cell again
            if r + 1 < m and g[r + 1][c] and path(r + 1, c):
                return True
            return c + 1 < n and g[r][c + 1] == 1 and path(r, c + 1)

        return not path(0, 0) or not path(0, 0)  # no second path that avoids the first one's cells

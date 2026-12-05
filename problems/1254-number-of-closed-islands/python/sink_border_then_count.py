class Solution:
    def closedIsland(self, grid: List[List[int]]) -> int:
        g = [row[:] for row in grid]
        rows, cols = len(g), len(g[0])

        def sink(r: int, c: int) -> None:
            """Turn the whole land region containing (r, c) into water."""
            g[r][c] = 1
            stack = [(r, c)]
            while stack:
                y, x = stack.pop()
                for ny, nx in ((y + 1, x), (y - 1, x), (y, x + 1), (y, x - 1)):
                    if 0 <= ny < rows and 0 <= nx < cols and g[ny][nx] == 0:
                        g[ny][nx] = 1
                        stack.append((ny, nx))

        for r in range(rows):
            for c in range(cols):
                if (r in (0, rows - 1) or c in (0, cols - 1)) and g[r][c] == 0:
                    sink(r, c)  # land touching the border can never be closed
        islands = 0
        for r in range(rows):
            for c in range(cols):
                if g[r][c] == 0:
                    islands += 1  # every land region left is surrounded by water
                    sink(r, c)
        return islands

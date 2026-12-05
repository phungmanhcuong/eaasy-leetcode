class Solution:
    def orangesRotting(self, grid: List[List[int]]) -> int:
        rows, cols = len(grid), len(grid[0])
        g = [row[:] for row in grid]
        frontier = [(r, c) for r in range(rows) for c in range(cols) if g[r][c] == 2]  # sources at minute 0
        fresh = sum(v == 1 for row in g for v in row)
        minutes = 0
        while frontier and fresh:
            minutes += 1
            nxt = []
            for r, c in frontier:
                for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= nr < rows and 0 <= nc < cols and g[nr][nc] == 1:
                        g[nr][nc] = 2
                        fresh -= 1
                        nxt.append((nr, nc))
            frontier = nxt
        return minutes if fresh == 0 else -1

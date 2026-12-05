class Solution:
    def surfaceArea(self, grid: List[List[int]]) -> int:
        n = len(grid)
        area = 0
        for r in range(n):
            for c in range(n):
                h = grid[r][c]
                if h == 0:
                    continue
                area += 2  # top and bottom
                for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    neighbour = grid[nr][nc] if 0 <= nr < n and 0 <= nc < n else 0
                    area += max(0, h - neighbour)  # the part of this side above the neighbouring tower
        return area

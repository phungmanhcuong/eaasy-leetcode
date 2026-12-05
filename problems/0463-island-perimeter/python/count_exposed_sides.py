class Solution:
    def islandPerimeter(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        perimeter = 0
        for r in range(m):
            for c in range(n):
                if grid[r][c] == 0:
                    continue
                for nr, nc in ((r - 1, c), (r + 1, c), (r, c - 1), (r, c + 1)):
                    # a side counts when the neighbour in that direction is water or outside the grid
                    if not (0 <= nr < m and 0 <= nc < n) or grid[nr][nc] == 0:
                        perimeter += 1
        return perimeter

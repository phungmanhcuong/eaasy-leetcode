class Solution:
    def surfaceArea(self, grid: List[List[int]]) -> int:
        n = len(grid)
        area = 0
        for r in range(n):
            for c in range(n):
                h = grid[r][c]
                if h:
                    area += 4 * h + 2  # four sides of height h, plus top and bottom
                # the faces glued to the tower below and to the right are hidden on both towers
                if r + 1 < n:
                    area -= 2 * min(h, grid[r + 1][c])
                if c + 1 < n:
                    area -= 2 * min(h, grid[r][c + 1])
        return area

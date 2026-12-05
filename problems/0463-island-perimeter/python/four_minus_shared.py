class Solution:
    def islandPerimeter(self, grid: List[List[int]]) -> int:
        land = shared = 0  # shared: edges between two land cells
        for r, row in enumerate(grid):
            for c, cell in enumerate(row):
                if cell:
                    land += 1
                    if r > 0 and grid[r - 1][c]:
                        shared += 1  # look only up and left: every shared edge is seen once
                    if c > 0 and row[c - 1]:
                        shared += 1
        return 4 * land - 2 * shared  # a shared edge removes one side from each of its two cells

class Solution:
    def rotateGrid(self, grid: List[List[int]], k: int) -> List[List[int]]:
        m, n = len(grid), len(grid[0])
        for layer in range(min(m, n) // 2):
            top, left, bottom, right = layer, layer, m - 1 - layer, n - 1 - layer
            cells = ([(r, left) for r in range(top, bottom)]  # down the left side
                     + [(bottom, c) for c in range(left, right)]  # along the bottom
                     + [(r, right) for r in range(bottom, top, -1)]  # up the right side
                     + [(top, c) for c in range(right, left, -1)])  # back along the top
            values = [grid[r][c] for r, c in cells]
            shift = k % len(cells)
            for i, v in enumerate(values):
                r, c = cells[(i + shift) % len(cells)]  # each value moves `shift` steps counter-clockwise
                grid[r][c] = v
        return grid

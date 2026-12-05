class Solution:
    def largest1BorderedSquare(self, grid: List[List[int]]) -> int:
        rows, cols = len(grid), len(grid[0])
        left = [[0] * cols for _ in range(rows)]  # ones ending at (r, c), going left
        up = [[0] * cols for _ in range(rows)]  # ones ending at (r, c), going up
        for r in range(rows):
            for c in range(cols):
                if grid[r][c]:
                    left[r][c] = (left[r][c - 1] if c else 0) + 1
                    up[r][c] = (up[r - 1][c] if r else 0) + 1
        best = 0
        for r in range(rows):
            for c in range(cols):
                # (r, c) as the bottom-right corner: the bottom and right sides limit the size
                for side in range(min(left[r][c], up[r][c]), best, -1):
                    # the top side ends at (r - side + 1, c), the left side ends at (r, c - side + 1)
                    if left[r - side + 1][c] >= side and up[r][c - side + 1] >= side:
                        best = side
                        break
        return best * best

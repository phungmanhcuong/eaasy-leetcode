class Solution:
    def maxIncreaseKeepingSkyline(self, grid: List[List[int]]) -> int:
        row_max = [max(row) for row in grid]  # the skyline seen from the side
        col_max = [max(col) for col in zip(*grid)]  # the skyline seen from the front
        # every building may grow up to the lower of its two limits
        return sum(min(row_max[r], col_max[c]) - h for r, row in enumerate(grid) for c, h in enumerate(row))

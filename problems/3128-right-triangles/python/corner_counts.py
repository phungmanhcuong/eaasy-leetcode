class Solution:
    def numberOfRightTriangles(self, grid: List[List[int]]) -> int:
        row_ones = [sum(r) for r in grid]
        col_ones = [sum(c) for c in zip(*grid)]
        # each 1 is a corner: one partner in its row times one partner in its column
        return sum((row_ones[i] - 1) * (col_ones[j] - 1)
                   for i, row in enumerate(grid) for j, v in enumerate(row) if v == 1)

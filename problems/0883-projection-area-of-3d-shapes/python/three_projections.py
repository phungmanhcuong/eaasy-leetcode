class Solution:
    def projectionArea(self, grid: List[List[int]]) -> int:
        top = sum(v > 0 for row in grid for v in row)  # one unit square per non-empty cell
        side = sum(max(row) for row in grid)  # each row shows its tallest tower
        front = sum(max(col) for col in zip(*grid))  # each column shows its tallest tower
        return top + side + front

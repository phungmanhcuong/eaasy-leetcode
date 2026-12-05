class Solution:
    def minimumArea(self, grid: List[List[int]]) -> int:
        cells = [(i, j) for i, row in enumerate(grid) for j, v in enumerate(row) if v == 1]
        rows = [i for i, _ in cells]
        cols = [j for _, j in cells]
        return (max(rows) - min(rows) + 1) * (max(cols) - min(cols) + 1)

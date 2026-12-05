class Solution:
    def countServers(self, grid: List[List[int]]) -> int:
        in_row = [sum(row) for row in grid]
        in_col = [sum(col) for col in zip(*grid)]
        return sum(
            1
            for r, row in enumerate(grid)
            for c, v in enumerate(row)
            if v and (in_row[r] > 1 or in_col[c] > 1)  # another server shares its row or its column
        )

class NumMatrix:
    def __init__(self, matrix: List[List[int]]):
        # row_prefix[r][c]: sum of the first c values of row r
        self.row_prefix = [list(accumulate(row, initial=0)) for row in matrix]

    def sumRegion(self, row1: int, col1: int, row2: int, col2: int) -> int:
        # one 1-D range sum per row
        return sum(self.row_prefix[r][col2 + 1] - self.row_prefix[r][col1] for r in range(row1, row2 + 1))

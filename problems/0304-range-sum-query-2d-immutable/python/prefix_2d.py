class NumMatrix:
    def __init__(self, matrix: List[List[int]]):
        m, n = len(matrix), len(matrix[0])
        # total[r][c]: sum of the block of the first r rows and first c columns
        self.total = [[0] * (n + 1) for _ in range(m + 1)]
        for r in range(m):
            for c in range(n):
                # above + left - (the part counted twice) + the cell itself
                self.total[r + 1][c + 1] = (
                    self.total[r][c + 1] + self.total[r + 1][c] - self.total[r][c] + matrix[r][c]
                )

    def sumRegion(self, row1: int, col1: int, row2: int, col2: int) -> int:
        t = self.total
        # big block - the rows above - the columns to the left + the corner that was subtracted twice
        return t[row2 + 1][col2 + 1] - t[row1][col2 + 1] - t[row2 + 1][col1] + t[row1][col1]

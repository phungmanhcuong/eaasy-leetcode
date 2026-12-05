class SubrectangleQueries:
    def __init__(self, rectangle: List[List[int]]):
        self.grid = rectangle
        self.updates = []  # (row1, col1, row2, col2, value), oldest first

    def updateSubrectangle(self, row1: int, col1: int, row2: int, col2: int, newValue: int) -> None:
        self.updates.append((row1, col1, row2, col2, newValue))  # just remember it

    def getValue(self, row: int, col: int) -> int:
        for r1, c1, r2, c2, value in reversed(self.updates):  # the newest update wins
            if r1 <= row <= r2 and c1 <= col <= c2:
                return value
        return self.grid[row][col]  # no update covers this cell

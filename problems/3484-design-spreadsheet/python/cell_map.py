class Spreadsheet:
    def __init__(self, rows: int):
        self.cells = {}  # only cells that were set

    def setCell(self, cell: str, value: int) -> None:
        self.cells[cell] = value

    def resetCell(self, cell: str) -> None:
        self.cells.pop(cell, None)  # back to 0

    def getValue(self, formula: str) -> int:
        left, right = formula[1:].split("+")  # skip the '='
        return self._read(left) + self._read(right)

    def _read(self, part: str) -> int:
        return self.cells.get(part, 0) if part[0].isalpha() else int(part)  # a cell name or a number

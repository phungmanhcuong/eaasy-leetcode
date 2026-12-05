class Solution:
    def getRow(self, rowIndex: int) -> List[int]:
        row = [1] + [0] * rowIndex  # row 0, padded with zeros
        for r in range(1, rowIndex + 1):
            for c in range(r, 0, -1):  # right to left: row[c - 1] is still the value from the row above
                row[c] += row[c - 1]
        return row

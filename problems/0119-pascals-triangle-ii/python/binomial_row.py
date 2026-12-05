class Solution:
    def getRow(self, rowIndex: int) -> List[int]:
        row = [1]
        for c in range(rowIndex):
            row.append(row[-1] * (rowIndex - c) // (c + 1))  # the next coefficient from the previous one
        return row

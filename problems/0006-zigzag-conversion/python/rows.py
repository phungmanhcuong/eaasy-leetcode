class Solution:
    def convert(self, s: str, numRows: int) -> str:
        if numRows == 1 or numRows >= len(s):
            return s  # a single row or a single column: nothing moves
        rows = [[] for _ in range(numRows)]
        row, step = 0, 1  # step is +1 while going down, -1 while going up
        for c in s:
            rows[row].append(c)
            if row == 0:
                step = 1
            elif row == numRows - 1:
                step = -1
            row += step
        return "".join("".join(r) for r in rows)

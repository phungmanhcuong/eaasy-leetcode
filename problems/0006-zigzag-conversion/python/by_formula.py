class Solution:
    def convert(self, s: str, numRows: int) -> str:
        if numRows == 1 or numRows >= len(s):
            return s
        n = len(s)
        period = 2 * (numRows - 1)  # one trip down and up again
        res = []
        for row in range(numRows):
            for base in range(0, n - row, period):
                res.append(s[base + row])  # the character on the way down
                up = base + period - row  # the character of this row on the way up
                if 0 < row < numRows - 1 and up < n:
                    res.append(s[up])
        return "".join(res)

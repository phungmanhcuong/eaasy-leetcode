class Solution:
    def generate(self, numRows: int) -> List[List[int]]:
        res = []
        for r in range(numRows):
            row = [1] * (r + 1)  # the two edges are 1; the inside is filled below
            for c in range(1, r):
                row[c] = res[r - 1][c - 1] + res[r - 1][c]  # the two numbers above
            res.append(row)
        return res

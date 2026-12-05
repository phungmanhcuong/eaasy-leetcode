class Solution:
    def restoreMatrix(self, rowSum: List[int], colSum: List[int]) -> List[List[int]]:
        row_left, col_left = rowSum[:], colSum[:]  # what each row and column still needs
        res = [[0] * len(colSum) for _ in rowSum]
        for r in range(len(rowSum)):
            for c in range(len(colSum)):
                v = min(row_left[r], col_left[c])  # as much as both still allow
                res[r][c] = v
                row_left[r] -= v
                col_left[c] -= v
        return res

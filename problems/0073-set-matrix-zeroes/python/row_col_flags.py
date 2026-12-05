class Solution:
    def setZeroes(self, matrix: List[List[int]]) -> None:
        m, n = len(matrix), len(matrix[0])
        # pass 1: only look
        zero_rows = {r for r in range(m) for c in range(n) if matrix[r][c] == 0}
        zero_cols = {c for r in range(m) for c in range(n) if matrix[r][c] == 0}
        # pass 2: only write
        for r in range(m):
            for c in range(n):
                if r in zero_rows or c in zero_cols:
                    matrix[r][c] = 0

class Solution:
    def rotate(self, matrix: List[List[int]]) -> None:
        n = len(matrix)
        # 1. transpose: mirror across the main diagonal (row r becomes column r)
        for r in range(n):
            for c in range(r + 1, n):
                matrix[r][c], matrix[c][r] = matrix[c][r], matrix[r][c]
        # 2. mirror left-right: reverse every row
        for row in matrix:
            row.reverse()

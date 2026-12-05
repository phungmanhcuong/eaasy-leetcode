class Solution:
    def rotate(self, matrix: List[List[int]]) -> None:
        n = len(matrix)
        for r in range(n // 2):  # one ring per pass, from the outside in
            for c in range(r, n - 1 - r):
                # the four cells that trade places under a quarter turn: top <- left <- bottom <- right <- top
                (
                    matrix[r][c],
                    matrix[n - 1 - c][r],
                    matrix[n - 1 - r][n - 1 - c],
                    matrix[c][n - 1 - r],
                ) = (
                    matrix[n - 1 - c][r],
                    matrix[n - 1 - r][n - 1 - c],
                    matrix[c][n - 1 - r],
                    matrix[r][c],
                )

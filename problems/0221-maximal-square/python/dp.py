class Solution:
    def maximalSquare(self, matrix: List[List[str]]) -> int:
        n = len(matrix[0])
        side = [0] * (n + 1)  # side[c + 1]: largest square whose bottom-right corner is (r, c)
        best = 0
        for row in matrix:
            diagonal = 0  # the value of (r - 1, c - 1)
            for c in range(n):
                above = side[c + 1]  # the value of (r - 1, c), about to be overwritten
                if row[c] == "1":
                    # limited by the squares ending above, to the left and diagonally
                    side[c + 1] = 1 + min(diagonal, above, side[c])
                    best = max(best, side[c + 1])
                else:
                    side[c + 1] = 0
                diagonal = above
        return best * best

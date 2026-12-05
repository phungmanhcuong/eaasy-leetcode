class Solution:
    def minFallingPathSum(self, matrix: List[List[int]]) -> int:
        n = len(matrix)
        best = matrix[0][:]  # best[c]: cheapest falling path that ends in column c of the current row
        for row in matrix[1:]:
            best = [row[c] + min(best[max(c - 1, 0) : c + 2]) for c in range(n)]  # the three cells above
        return min(best)

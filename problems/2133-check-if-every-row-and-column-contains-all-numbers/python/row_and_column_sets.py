class Solution:
    def checkValid(self, matrix: List[List[int]]) -> bool:
        n = len(matrix)
        full = set(range(1, n + 1))
        return all(set(row) == full for row in matrix) and all(set(col) == full for col in zip(*matrix))

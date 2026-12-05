class Solution:
    def isToeplitzMatrix(self, matrix: List[List[int]]) -> bool:
        # each row without its first element must equal the row above without its last element
        return all(row[1:] == above[:-1] for above, row in zip(matrix, matrix[1:]))

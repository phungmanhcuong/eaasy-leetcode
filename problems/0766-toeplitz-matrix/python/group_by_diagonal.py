class Solution:
    def isToeplitzMatrix(self, matrix: List[List[int]]) -> bool:
        value_of = {}  # row - column identifies a diagonal
        for r, row in enumerate(matrix):
            for c, x in enumerate(row):
                if value_of.setdefault(r - c, x) != x:
                    return False
        return True

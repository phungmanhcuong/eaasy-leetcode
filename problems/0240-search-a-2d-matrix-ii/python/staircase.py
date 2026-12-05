class Solution:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        r, c = 0, len(matrix[0]) - 1  # top-right corner: largest of its row, smallest of its column
        while r < len(matrix) and c >= 0:
            value = matrix[r][c]
            if value == target:
                return True
            if value > target:
                c -= 1  # everything below in this column is even larger: the column is out
            else:
                r += 1  # everything to the left in this row is even smaller: the row is out
        return False

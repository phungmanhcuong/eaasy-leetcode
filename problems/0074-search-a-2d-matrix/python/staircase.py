class Solution:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        r, c = 0, len(matrix[0]) - 1  # top-right corner: smallest of its column, largest of its row
        while r < len(matrix) and c >= 0:
            if matrix[r][c] == target:
                return True
            if matrix[r][c] > target:
                c -= 1  # everything below in this column is larger still: drop the column
            else:
                r += 1  # everything to the left in this row is smaller still: drop the row
        return False

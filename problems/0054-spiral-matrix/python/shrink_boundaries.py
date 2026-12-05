class Solution:
    def spiralOrder(self, matrix: List[List[int]]) -> List[int]:
        res = []
        top, bottom = 0, len(matrix) - 1
        left, right = 0, len(matrix[0]) - 1
        while top <= bottom and left <= right:
            res.extend(matrix[top][c] for c in range(left, right + 1))  # top row, left to right
            top += 1
            res.extend(matrix[r][right] for r in range(top, bottom + 1))  # right column, downwards
            right -= 1
            if top <= bottom:  # a row is left: without this test a single row would be read twice
                res.extend(matrix[bottom][c] for c in range(right, left - 1, -1))  # bottom row, right to left
                bottom -= 1
            if left <= right:  # a column is left
                res.extend(matrix[r][left] for r in range(bottom, top - 1, -1))  # left column, upwards
                left += 1
        return res

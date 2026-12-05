class Solution:
    def largestSubmatrix(self, matrix: List[List[int]]) -> int:
        height = [0] * len(matrix[0])  # 1s stacked up in each column, ending at the current row
        best = 0
        for row in matrix:
            height = [h + 1 if v else 0 for h, v in zip(height, row)]
            for width, h in enumerate(sorted(height, reverse=True), 1):  # tallest columns side by side
                best = max(best, h * width)  # the `width` tallest columns are all at least h tall
        return best

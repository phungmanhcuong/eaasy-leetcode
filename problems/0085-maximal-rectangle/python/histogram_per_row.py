class Solution:
    def maximalRectangle(self, matrix: List[List[str]]) -> int:
        def largest_in_histogram(heights: List[int]) -> int:
            """Problem 84."""
            stack = []
            best = 0
            for i, h in enumerate(heights + [0]):
                while stack and heights[stack[-1]] > h:
                    height = heights[stack.pop()]
                    left = stack[-1] if stack else -1
                    best = max(best, height * (i - left - 1))
                stack.append(i)
            return best

        n = len(matrix[0])
        heights = [0] * n  # heights[c]: number of consecutive 1s ending at the current row in column c
        best = 0
        for row in matrix:
            for c in range(n):
                heights[c] = heights[c] + 1 if row[c] == "1" else 0
            best = max(best, largest_in_histogram(heights))
        return best

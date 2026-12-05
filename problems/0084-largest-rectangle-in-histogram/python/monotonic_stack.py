class Solution:
    def largestRectangleArea(self, heights: List[int]) -> int:
        stack = []  # indices of bars with non-decreasing heights
        best = 0
        for i, h in enumerate(heights + [0]):  # a final bar of height 0 empties the stack
            while stack and heights[stack[-1]] > h:
                height = heights[stack.pop()]  # this bar ends here: i is its first lower bar on the right
                left = stack[-1] if stack else -1  # its nearest lower-or-equal bar on the left
                best = max(best, height * (i - left - 1))
            stack.append(i)
        return best

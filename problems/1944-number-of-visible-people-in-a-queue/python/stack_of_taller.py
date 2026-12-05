class Solution:
    def canSeePersonsCount(self, heights: List[int]) -> List[int]:
        res = [0] * len(heights)
        stack = []  # heights to the right that are not hidden, growing downward
        for i in range(len(heights) - 1, -1, -1):
            seen = 0
            while stack and stack[-1] < heights[i]:
                stack.pop()  # a shorter person: visible, and hidden from everyone further left
                seen += 1
            if stack:
                seen += 1  # the first taller person is visible too (and blocks the rest)
            res[i] = seen
            stack.append(heights[i])
        return res

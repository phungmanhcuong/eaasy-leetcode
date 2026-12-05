class Solution:
    def maxWidthRamp(self, nums: List[int]) -> int:
        stack = []  # indices whose values are strictly decreasing: prefix minima
        for i, x in enumerate(nums):
            if not stack or x < nums[stack[-1]]:
                stack.append(i)  # a later index with a larger or equal value is never a better left end
        best = 0
        for j in range(len(nums) - 1, -1, -1):
            while stack and nums[stack[-1]] <= nums[j]:
                best = max(best, j - stack.pop())  # j is the farthest right end for this candidate
        return best

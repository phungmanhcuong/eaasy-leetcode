class Solution:
    def validSubarraySize(self, nums: List[int], threshold: int) -> int:
        n = len(nums)
        left, right = [-1] * n, [n] * n  # the nearest smaller number on each side
        stack = []
        for i, x in enumerate(nums):
            while stack and nums[stack[-1]] >= x:
                right[stack.pop()] = i
            left[i] = stack[-1] if stack else -1
            stack.append(i)
        for i, x in enumerate(nums):
            length = right[i] - left[i] - 1  # the widest window where x is the smallest
            if x * length > threshold:
                return length  # every number in it is > threshold / length
        return -1

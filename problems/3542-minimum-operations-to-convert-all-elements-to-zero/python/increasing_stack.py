class Solution:
    def minOperations(self, nums: List[int]) -> int:
        stack, ops = [], 0
        for x in nums:
            while stack and stack[-1] > x:
                stack.pop()  # x stands in the way: bigger values before it are finished
            if x > 0 and (not stack or stack[-1] < x):
                stack.append(x)  # a new value: one more operation
                ops += 1
        return ops

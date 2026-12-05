class Solution:
    def maxSumMinProduct(self, nums: List[int]) -> int:
        n = len(nums)
        prefix = [0, *accumulate(nums)]
        left, right = [0] * n, [n] * n  # the stretch where nums[i] is the minimum: [left, right)
        stack = []
        for i, x in enumerate(nums):
            while stack and nums[stack[-1]] >= x:
                right[stack.pop()] = i
            left[i] = stack[-1] + 1 if stack else 0
            stack.append(i)
        best = max(x * (prefix[right[i]] - prefix[left[i]]) for i, x in enumerate(nums))  # take the whole stretch
        return best % 1_000_000_007

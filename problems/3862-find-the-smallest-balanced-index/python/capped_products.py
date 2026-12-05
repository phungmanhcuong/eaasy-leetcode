class Solution:
    def smallestBalancedIndex(self, nums: List[int]) -> int:
        n = len(nums)
        cap = 2 * 10**14  # above any possible sum (1e5 * 1e9)
        right = [1] * (n + 1)  # product of nums[i:], capped
        for i in range(n - 1, -1, -1):
            right[i] = min(cap, right[i + 1] * nums[i])
        left = 0  # sum of nums[:i]
        for i, x in enumerate(nums):
            if left == right[i + 1]:
                return i
            left += x
        return -1

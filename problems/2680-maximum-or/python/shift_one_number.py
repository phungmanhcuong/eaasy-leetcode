class Solution:
    def maximumOr(self, nums: List[int], k: int) -> int:
        n = len(nums)
        suffix = [0] * (n + 1)  # OR of nums[i:]
        for i in range(n - 1, -1, -1):
            suffix[i] = suffix[i + 1] | nums[i]
        best = prefix = 0  # prefix: OR of nums[:i]
        for i, x in enumerate(nums):
            best = max(best, prefix | (x << k) | suffix[i + 1])  # double only nums[i]
            prefix |= x
        return best

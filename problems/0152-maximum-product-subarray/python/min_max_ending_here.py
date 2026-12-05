class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        best = nums[0]
        high = low = 1  # largest and smallest product of a subarray ending at the previous index
        for x in nums:
            a, b = high * x, low * x
            high = max(x, a, b)  # start fresh, or extend either extreme
            low = min(x, a, b)
            best = max(best, high)
        return best

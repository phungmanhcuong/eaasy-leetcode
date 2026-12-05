class Solution:
    def maxSubArray(self, nums: List[int]) -> int:
        best = nums[0]
        cur = 0  # the best sum of a subarray that ends at the previous index
        for x in nums:
            cur = max(cur, 0) + x  # extend the previous run, unless it is negative: then start fresh
            best = max(best, cur)
        return best

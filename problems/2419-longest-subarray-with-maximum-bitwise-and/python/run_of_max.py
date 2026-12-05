class Solution:
    def longestSubarray(self, nums: List[int]) -> int:
        top = max(nums)
        run = best = 0
        for x in nums:
            run = run + 1 if x == top else 0  # any other number would lower the AND
            best = max(best, run)
        return best

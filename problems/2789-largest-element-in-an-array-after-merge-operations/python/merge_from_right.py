class Solution:
    def maxArrayValue(self, nums: List[int]) -> int:
        cur = best = nums[-1]  # the value being built at the right
        for x in reversed(nums[:-1]):
            cur = cur + x if x <= cur else x  # merge, or start over
            best = max(best, cur)
        return best

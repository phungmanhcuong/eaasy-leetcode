class Solution:
    def maximumDifference(self, nums: List[int]) -> int:
        low, best = nums[0], -1
        for x in nums[1:]:
            if x > low:
                best = max(best, x - low)  # must be strictly bigger
            low = min(low, x)
        return best

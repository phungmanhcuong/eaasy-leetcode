class Solution:
    def peakValleyDifference(self, nums: List[int]) -> int:
        diff = 0
        for a, x, b in zip(nums, nums[1:], nums[2:]):
            if x > a and x > b:
                diff += x  # a peak
            elif x < a and x < b:
                diff -= x  # a valley
        return diff

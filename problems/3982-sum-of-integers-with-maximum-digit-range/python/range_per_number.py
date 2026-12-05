class Solution:
    def maxDigitRange(self, nums: List[int]) -> int:
        ranges = [int(max(str(x))) - int(min(str(x))) for x in nums]
        best = max(ranges)
        return sum(x for x, r in zip(nums, ranges) if r == best)

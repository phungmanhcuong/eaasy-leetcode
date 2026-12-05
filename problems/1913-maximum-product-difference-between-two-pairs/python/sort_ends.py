class Solution:
    def maxProductDifference(self, nums: List[int]) -> int:
        a = sorted(nums)
        return a[-1] * a[-2] - a[0] * a[1]  # biggest pair minus smallest pair

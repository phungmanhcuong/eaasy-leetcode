class Solution:
    def maxAbsoluteSum(self, nums: List[int]) -> int:
        prefixes = [0, *accumulate(nums)]  # the empty prefix counts as 0
        return max(prefixes) - min(prefixes)  # the biggest gap between two prefix sums

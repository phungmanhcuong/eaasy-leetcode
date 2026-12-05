class Solution:
    def maximumMedianSum(self, nums: List[int]) -> int:
        a = sorted(nums, reverse=True)
        return sum(a[1: 2 * (len(a) // 3): 2])  # the 2nd, 4th, 6th, ... largest

class Solution:
    def maxSum(self, nums: List[int]) -> int:
        top = max(nums)
        return top if top <= 0 else sum({x for x in nums if x > 0})  # each positive value once

from functools import reduce
from operator import xor


class Solution:
    def longestSubsequence(self, nums: List[int]) -> int:
        if reduce(xor, nums, 0):
            return len(nums)  # everything already works
        return len(nums) - 1 if any(nums) else 0  # drop one non-zero number

class Solution:
    def minImpossibleOR(self, nums: List[int]) -> int:
        seen = set(nums)
        p = 1
        while p in seen:
            p <<= 1  # a power of 2 can only come from itself
        return p

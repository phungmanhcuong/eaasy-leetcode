class Solution:
    def singleNumber(self, nums: List[int]) -> int:
        res = 0
        for x in nums:
            res ^= x  # equal values cancel: x ^ x = 0
        return res

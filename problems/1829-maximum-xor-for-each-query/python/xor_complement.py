class Solution:
    def getMaximumXor(self, nums: List[int], maximumBit: int) -> List[int]:
        mask = (1 << maximumBit) - 1  # all ones in the allowed bits
        x = 0
        for v in nums:
            x ^= v
        res = []
        for v in reversed(nums):
            res.append(x ^ mask)  # x ^ k is largest when it is all ones
            x ^= v  # remove the last number for the next query
        return res

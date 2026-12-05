class Solution:
    def singleNumber(self, nums: List[int]) -> List[int]:
        xor = 0
        for x in nums:
            xor ^= x  # the pairs cancel: xor = a ^ b for the two singles a and b
        bit = xor & -xor  # one bit in which a and b differ (the lowest)
        a = b = 0
        for x in nums:
            if x & bit:
                b ^= x  # the group with that bit: one single and some pairs
            else:
                a ^= x  # the group without it: the other single and the remaining pairs
        return [a, b]

class Solution:
    def findComplement(self, num: int) -> int:
        res = 0
        place = 1  # value of the current bit position
        while num > 0:
            if num & 1 == 0:
                res |= place  # a 0 becomes a 1
            num >>= 1
            place <<= 1
        return res

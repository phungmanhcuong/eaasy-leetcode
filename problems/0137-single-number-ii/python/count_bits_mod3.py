class Solution:
    def singleNumber(self, nums: List[int]) -> int:
        res = 0
        for bit in range(32):
            count = sum((x >> bit) & 1 for x in nums)
            if count % 3:  # the triples contribute a multiple of 3; the rest is the single value's bit
                res |= 1 << bit
        # Python integers have no fixed width: read bit 31 as the sign bit of a 32-bit number
        return res - (1 << 32) if res >= 1 << 31 else res

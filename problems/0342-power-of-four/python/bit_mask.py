class Solution:
    def isPowerOfFour(self, n: int) -> bool:
        # one bit set (power of two), and that bit sits at an even position: 0x55555555 = 0101...0101
        return n > 0 and n & (n - 1) == 0 and n & 0x55555555 != 0

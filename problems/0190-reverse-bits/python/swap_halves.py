class Solution:
    def reverseBits(self, n: int) -> int:
        n = ((n >> 16) | (n << 16)) & 0xFFFFFFFF  # swap the two 16-bit halves (cut back to 32 bits)
        n = ((n & 0xFF00FF00) >> 8) | ((n & 0x00FF00FF) << 8)  # swap bytes inside each half
        n = ((n & 0xF0F0F0F0) >> 4) | ((n & 0x0F0F0F0F) << 4)  # swap nibbles inside each byte
        n = ((n & 0xCCCCCCCC) >> 2) | ((n & 0x33333333) << 2)  # swap pairs inside each nibble
        n = ((n & 0xAAAAAAAA) >> 1) | ((n & 0x55555555) << 1)  # swap the two bits of each pair
        return n

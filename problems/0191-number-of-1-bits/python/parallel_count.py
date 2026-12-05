class Solution:
    def hammingWeight(self, n: int) -> int:
        n = (n & 0x55555555) + ((n >> 1) & 0x55555555)  # each 2-bit field holds the count of its two bits
        n = (n & 0x33333333) + ((n >> 2) & 0x33333333)  # each 4-bit field holds the count of its four bits
        n = (n & 0x0F0F0F0F) + ((n >> 4) & 0x0F0F0F0F)  # bytes
        n = (n & 0x00FF00FF) + ((n >> 8) & 0x00FF00FF)  # 16-bit halves
        return (n & 0x0000FFFF) + (n >> 16)

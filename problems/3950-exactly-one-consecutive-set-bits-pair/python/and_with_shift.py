class Solution:
    def consecutiveSetBits(self, n: int) -> bool:
        return bin(n & (n >> 1)).count("1") == 1  # one 1 per pair of neighbouring 1s

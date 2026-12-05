class Solution:
    def binaryGap(self, n: int) -> int:
        ones = [i for i, bit in enumerate(bin(n)[2:]) if bit == "1"]
        return max((b - a for a, b in zip(ones, ones[1:])), default=0)  # gaps between neighbouring ones

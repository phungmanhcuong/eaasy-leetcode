class Solution:
    def minimumFlips(self, n: int) -> int:
        s = bin(n)[2:]
        return sum(1 for a, b in zip(s, reversed(s)) if a != b)  # bits that differ from their mirror

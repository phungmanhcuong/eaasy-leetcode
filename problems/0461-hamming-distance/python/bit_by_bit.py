class Solution:
    def hammingDistance(self, x: int, y: int) -> int:
        return sum((x >> bit & 1) != (y >> bit & 1) for bit in range(31))

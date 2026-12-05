class Solution:
    def minRotations(self, s: str) -> int:
        at = total = 0
        for c in s:
            d = abs(int(c) - at)
            total += min(d, 10 - d)  # the shorter way around
            at = int(c)
        return total

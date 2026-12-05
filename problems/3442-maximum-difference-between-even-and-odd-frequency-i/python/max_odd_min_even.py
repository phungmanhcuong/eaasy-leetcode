class Solution:
    def maxDifference(self, s: str) -> int:
        counts = Counter(s).values()
        return max(c for c in counts if c % 2) - min(c for c in counts if c % 2 == 0)

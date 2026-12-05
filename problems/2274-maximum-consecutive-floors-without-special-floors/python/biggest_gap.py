class Solution:
    def maxConsecutive(self, bottom: int, top: int, special: List[int]) -> int:
        s = sorted(special)
        best = max(s[0] - bottom, top - s[-1])  # below the first and above the last
        for a, b in zip(s, s[1:]):
            best = max(best, b - a - 1)  # floors strictly between two special ones
        return best

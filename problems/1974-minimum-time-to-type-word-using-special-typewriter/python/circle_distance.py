class Solution:
    def minTimeToType(self, word: str) -> int:
        time, at = 0, "a"
        for c in word:
            d = abs(ord(c) - ord(at))
            time += min(d, 26 - d) + 1  # the shorter way round, then type
            at = c
        return time

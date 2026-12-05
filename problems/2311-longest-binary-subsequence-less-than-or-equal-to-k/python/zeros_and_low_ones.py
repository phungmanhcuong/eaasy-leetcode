class Solution:
    def longestSubsequence(self, s: str, k: int) -> int:
        length = value = 0
        for place, c in enumerate(reversed(s)):  # from the right: the place value of each kept bit
            if c == "0":
                length += 1  # a 0 never adds value
            elif place < 31 and value + (1 << place) <= k:
                value += 1 << place  # a 1 here still fits
                length += 1
        return length

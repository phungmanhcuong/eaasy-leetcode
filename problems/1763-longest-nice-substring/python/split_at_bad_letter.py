class Solution:
    def longestNiceSubstring(self, s: str) -> str:
        present = set(s)
        for i, c in enumerate(s):
            if c.swapcase() not in present:
                # c can never be in a nice substring: the answer lies fully on one side of it
                left = self.longestNiceSubstring(s[:i])
                right = self.longestNiceSubstring(s[i + 1 :])
                return left if len(left) >= len(right) else right  # the earlier one on ties
        return s  # every letter has its other case here: the whole string is nice

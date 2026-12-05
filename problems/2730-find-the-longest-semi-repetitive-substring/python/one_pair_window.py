class Solution:
    def longestSemiRepetitiveSubstring(self, s: str) -> int:
        left, last_pair, best = 0, -1, 1  # last_pair: right index of the latest equal pair in the window
        for right in range(1, len(s)):
            if s[right] == s[right - 1]:
                if last_pair != -1:
                    left = last_pair  # a second pair: drop everything up to the first one's left digit
                last_pair = right
            best = max(best, right - left + 1)
        return best

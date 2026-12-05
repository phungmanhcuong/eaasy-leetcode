class Solution:
    def firstMatchingIndex(self, s: str) -> int:
        n = len(s)
        return next((i for i in range(n) if s[i] == s[n - 1 - i]), -1)

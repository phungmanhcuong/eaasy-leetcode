class Solution:
    def repeatedSubstringPattern(self, s: str) -> bool:
        n = len(s)
        fail = [0] * n  # fail[i]: length of the longest proper prefix of s[:i + 1] that is also its suffix
        k = 0
        for i in range(1, n):
            while k and s[i] != s[k]:
                k = fail[k - 1]
            if s[i] == s[k]:
                k += 1
            fail[i] = k
        border = fail[-1]
        period = n - border  # shifting s by this much maps it onto itself
        return border > 0 and n % period == 0

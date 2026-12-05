class Solution:
    def longestPrefix(self, s: str) -> str:
        pi = [0] * len(s)  # pi[i]: longest proper prefix of s[:i+1] that is also its suffix
        for i in range(1, len(s)):
            k = pi[i - 1]
            while k and s[i] != s[k]:
                k = pi[k - 1]  # fall back to the next shorter candidate
            if s[i] == s[k]:
                k += 1
            pi[i] = k
        return s[: pi[-1]] if s else ""

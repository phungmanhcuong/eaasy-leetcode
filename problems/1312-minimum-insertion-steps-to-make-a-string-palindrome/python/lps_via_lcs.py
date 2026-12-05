class Solution:
    def minInsertions(self, s: str) -> int:
        n = len(s)
        r = s[::-1]
        prev = [0] * (n + 1)  # LCS of s and its reverse, one row at a time
        for a in s:
            cur = [0] * (n + 1)
            for j, b in enumerate(r, 1):
                cur[j] = prev[j - 1] + 1 if a == b else max(prev[j], cur[j - 1])
            prev = cur
        return n - prev[n]  # every letter outside the longest palindromic subsequence needs a partner

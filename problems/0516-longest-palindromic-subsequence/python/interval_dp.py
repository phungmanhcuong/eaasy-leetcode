class Solution:
    def longestPalindromeSubseq(self, s: str) -> int:
        n = len(s)
        # best[j]: for the current left end i, the longest palindromic subsequence inside s[i..j]
        best = [0] * n
        for i in range(n - 1, -1, -1):
            inner = 0  # the value for s[i+1..j-1], kept from the previous row
            best[i] = 1
            si = s[i]
            for j in range(i + 1, n):
                below = best[j]  # the value for s[i+1..j], before it is overwritten
                if si == s[j]:
                    best[j] = inner + 2  # both ends join the palindrome
                elif best[j - 1] > below:
                    best[j] = best[j - 1]  # drop the left end or the right end, whichever is better
                inner = below
        return best[n - 1]

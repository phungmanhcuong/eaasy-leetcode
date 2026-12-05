class Solution:
    def longestPalindrome(self, word1: str, word2: str) -> int:
        s = word1 + word2
        n, m = len(s), len(word1)
        lps = [[0] * n for _ in range(n)]  # lps[i][j]: longest palindromic subsequence of s[i..j]
        best = 0
        for i in range(n - 1, -1, -1):
            lps[i][i] = 1
            for j in range(i + 1, n):
                if s[i] == s[j]:
                    lps[i][j] = lps[i + 1][j - 1] + 2
                    if i < m <= j:  # the outer pair uses one letter from each word
                        best = max(best, lps[i][j])
                else:
                    lps[i][j] = max(lps[i + 1][j], lps[i][j - 1])
        return best

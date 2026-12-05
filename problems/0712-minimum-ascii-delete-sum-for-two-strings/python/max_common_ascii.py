class Solution:
    def minimumDeleteSum(self, s1: str, s2: str) -> int:
        m, n = len(s1), len(s2)
        keep = [[0] * (n + 1) for _ in range(m + 1)]  # largest ASCII sum of a common subsequence of the prefixes
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                if s1[i - 1] == s2[j - 1]:
                    keep[i][j] = keep[i - 1][j - 1] + ord(s1[i - 1])
                else:
                    keep[i][j] = max(keep[i - 1][j], keep[i][j - 1])
        total = sum(map(ord, s1)) + sum(map(ord, s2))
        return total - 2 * keep[m][n]  # a kept character survives in both strings

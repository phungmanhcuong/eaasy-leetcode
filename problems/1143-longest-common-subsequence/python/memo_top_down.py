class Solution:
    def longestCommonSubsequence(self, text1: str, text2: str) -> int:
        m, n = len(text1), len(text2)
        # filled from the ends towards (0, 0): lcs[i][j] is the LCS of text1[i:] and text2[j:]
        lcs = [[0] * (n + 1) for _ in range(m + 1)]
        for i in range(m - 1, -1, -1):
            for j in range(n - 1, -1, -1):
                if text1[i] == text2[j]:
                    lcs[i][j] = 1 + lcs[i + 1][j + 1]
                else:
                    lcs[i][j] = max(lcs[i + 1][j], lcs[i][j + 1])
        return lcs[0][0]

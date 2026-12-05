class Solution:
    def longestCommonSubsequence(self, text1: str, text2: str) -> int:
        n = len(text2)
        prev = [0] * (n + 1)  # LCS of the processed prefix of text1 with every prefix of text2
        for a in text1:
            cur = [0] * (n + 1)
            for j, b in enumerate(text2, 1):
                if a == b:
                    cur[j] = prev[j - 1] + 1  # both last characters join the subsequence
                else:
                    cur[j] = max(prev[j], cur[j - 1])  # drop one of the two last characters
            prev = cur
        return prev[n]

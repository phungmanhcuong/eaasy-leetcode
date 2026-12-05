class Solution:
    def longestPalindromeSubseq(self, s: str) -> int:
        t = s[::-1]
        n = len(s)
        row = [0] * (n + 1)  # LCS of the processed prefix of s with every prefix of t
        for c in s:
            diag = 0  # value from the previous row, one column to the left
            for j in range(1, n + 1):
                above = row[j]
                if c == t[j - 1]:
                    row[j] = diag + 1
                elif row[j - 1] > above:
                    row[j] = row[j - 1]
                diag = above
        return row[n]

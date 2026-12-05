class Solution:
    def minDistance(self, word1: str, word2: str) -> int:
        n = len(word2)
        row = [0] * (n + 1)  # LCS of the processed prefix of word1 with every prefix of word2
        for c in word1:
            diag = 0  # value from the previous row, one column to the left
            for j in range(1, n + 1):
                above = row[j]
                if c == word2[j - 1]:
                    row[j] = diag + 1
                elif row[j - 1] > above:
                    row[j] = row[j - 1]
                diag = above
        return len(word1) + n - 2 * row[n]  # everything outside the common subsequence is deleted

class Solution:
    def minDistance(self, word1: str, word2: str) -> int:
        n = len(word2)
        row = list(range(n + 1))  # empty prefix of word1: delete everything from word2's prefix
        for i, c in enumerate(word1, 1):
            diag = row[0]
            row[0] = i  # empty prefix of word2: delete everything from word1's prefix
            for j in range(1, n + 1):
                above = row[j]
                if c == word2[j - 1]:
                    row[j] = diag  # the last letters match: keep both
                else:
                    row[j] = 1 + min(above, row[j - 1])  # delete the last letter of one word
                diag = above
        return row[n]

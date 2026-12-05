class Solution:
    def minDistance(self, word1: str, word2: str) -> int:
        if len(word1) < len(word2):
            word1, word2 = word2, word1  # the distance is symmetric: put the shorter word on the row
        n = len(word2)
        row = list(range(n + 1))
        for i in range(1, len(word1) + 1):
            diagonal = row[0]  # dist[i - 1][j - 1]
            row[0] = i
            for j in range(1, n + 1):
                above = row[j]  # dist[i - 1][j]
                if word1[i - 1] == word2[j - 1]:
                    row[j] = diagonal
                else:
                    row[j] = 1 + min(diagonal, above, row[j - 1])
                diagonal = above
        return row[n]

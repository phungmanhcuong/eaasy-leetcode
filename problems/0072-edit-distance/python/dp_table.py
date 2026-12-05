class Solution:
    def minDistance(self, word1: str, word2: str) -> int:
        m, n = len(word1), len(word2)
        # dist[i][j]: fewest edits to turn the first i letters of word1 into the first j letters of word2
        dist = [[0] * (n + 1) for _ in range(m + 1)]
        for i in range(m + 1):
            dist[i][0] = i  # delete everything
        for j in range(n + 1):
            dist[0][j] = j  # insert everything
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                if word1[i - 1] == word2[j - 1]:
                    dist[i][j] = dist[i - 1][j - 1]  # last letters agree: no edit needed here
                else:
                    dist[i][j] = 1 + min(
                        dist[i - 1][j - 1],  # replace
                        dist[i - 1][j],  # delete from word1
                        dist[i][j - 1],  # insert into word1
                    )
        return dist[m][n]

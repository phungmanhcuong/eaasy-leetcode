class Solution:
    def numDistinct(self, s: str, t: str) -> int:
        m, n = len(s), len(t)
        # ways[i][j]: number of ways to pick the first j letters of t from the first i letters of s
        ways = [[0] * (n + 1) for _ in range(m + 1)]
        for i in range(m + 1):
            ways[i][0] = 1
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                ways[i][j] = ways[i - 1][j]  # do not use s[i-1]
                if s[i - 1] == t[j - 1]:
                    ways[i][j] += ways[i - 1][j - 1]  # use s[i-1] as t[j-1]
        return ways[m][n]

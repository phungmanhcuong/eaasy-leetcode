class Solution:
    def checkPartitioning(self, s: str) -> bool:
        n = len(s)
        pal = [[False] * n for _ in range(n)]  # pal[i][j]: s[i..j] reads the same both ways
        for i in range(n - 1, -1, -1):
            for j in range(i, n):
                pal[i][j] = s[i] == s[j] and (j - i < 2 or pal[i + 1][j - 1])
        return any(
            pal[0][a] and pal[a + 1][b] and pal[b + 1][n - 1]  # three palindromes
            for a in range(n - 2)
            for b in range(a + 1, n - 1)
        )

class Solution:
    def countSubstrings(self, s: str) -> int:
        n = len(s)
        pal = [[False] * n for _ in range(n)]  # pal[i][j]: s[i..j] is a palindrome
        count = 0
        for i in range(n - 1, -1, -1):  # i downwards, so that pal[i + 1][...] is ready
            for j in range(i, n):
                if s[i] == s[j] and (j - i < 2 or pal[i + 1][j - 1]):
                    pal[i][j] = True
                    count += 1
        return count

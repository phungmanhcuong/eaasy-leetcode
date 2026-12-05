class Solution:
    def longestPalindrome(self, s: str) -> str:
        n = len(s)
        pal = [[False] * n for _ in range(n)]  # pal[i][j]: s[i..j] is a palindrome
        start, length = 0, 1
        for i in range(n - 1, -1, -1):  # i downwards, so pal[i + 1][...] is ready
            for j in range(i, n):
                pal[i][j] = s[i] == s[j] and (j - i < 2 or pal[i + 1][j - 1])
                if pal[i][j] and j - i + 1 > length:
                    start, length = i, j - i + 1
        return s[start:start + length]

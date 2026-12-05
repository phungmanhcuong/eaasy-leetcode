class Solution:
    def minInsertions(self, s: str) -> int:
        n = len(s)
        need = [[0] * n for _ in range(n)]  # need[i][j]: insertions to make s[i..j] a palindrome
        for length in range(2, n + 1):
            for i in range(n - length + 1):
                j = i + length - 1
                if s[i] == s[j]:
                    need[i][j] = need[i + 1][j - 1] if length > 2 else 0  # the ends already match
                else:
                    need[i][j] = 1 + min(need[i + 1][j], need[i][j - 1])  # add a copy of one end
        return need[0][n - 1] if n else 0

class Solution:
    def partition(self, s: str) -> List[List[str]]:
        n = len(s)
        pal = [[False] * n for _ in range(n)]  # pal[i][j]: s[i..j] is a palindrome
        for i in range(n - 1, -1, -1):
            for j in range(i, n):
                pal[i][j] = s[i] == s[j] and (j - i < 2 or pal[i + 1][j - 1])
        res = []
        parts = []

        def build(start: int) -> None:
            if start == n:
                res.append(parts[:])
                return
            for end in range(start, n):
                if pal[start][end]:  # the next piece is s[start..end]
                    parts.append(s[start:end + 1])
                    build(end + 1)
                    parts.pop()

        build(0)
        return res

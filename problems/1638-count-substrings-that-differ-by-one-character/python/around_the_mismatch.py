class Solution:
    def countSubstrings(self, s: str, t: str) -> int:
        m, n = len(s), len(t)
        left = [[0] * (n + 1) for _ in range(m + 1)]  # equal letters running back from s[i-1], t[j-1]
        right = [[0] * (n + 2) for _ in range(m + 2)]  # equal letters running forward from s[i], t[j]
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                if s[i - 1] == t[j - 1]:
                    left[i][j] = left[i - 1][j - 1] + 1
        for i in range(m - 1, -1, -1):
            for j in range(n - 1, -1, -1):
                if s[i] == t[j]:
                    right[i][j] = right[i + 1][j + 1] + 1
        return sum(
            (left[i][j] + 1) * (right[i + 1][j + 1] + 1)  # how far it can extend on each side
            for i in range(m)
            for j in range(n)
            if s[i] != t[j]
        )

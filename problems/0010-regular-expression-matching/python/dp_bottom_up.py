class Solution:
    def isMatch(self, s: str, p: str) -> bool:
        m, n = len(s), len(p)
        # ok[i][j]: the first i characters of s match the first j characters of p
        ok = [[False] * (n + 1) for _ in range(m + 1)]
        ok[0][0] = True
        for j in range(2, n + 1):
            ok[0][j] = p[j - 1] == "*" and ok[0][j - 2]  # "x*" may stand for nothing
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                if p[j - 1] == "*":
                    rep = p[j - 2]  # the character the star repeats
                    zero = ok[i][j - 2]  # use "x*" zero times
                    more = rep in (".", s[i - 1]) and ok[i - 1][j]  # x* takes s[i-1]
                    ok[i][j] = zero or more
                else:
                    ok[i][j] = p[j - 1] in (".", s[i - 1]) and ok[i - 1][j - 1]
        return ok[m][n]

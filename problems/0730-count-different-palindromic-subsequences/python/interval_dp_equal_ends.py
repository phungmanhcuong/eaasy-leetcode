class Solution:
    def countPalindromicSubsequences(self, s: str) -> int:
        mod = 1_000_000_007
        n = len(s)
        # nxt[i]: the next index after i holding the same letter (n if none); prv[i]: the previous one (-1)
        nxt, prv = [n] * n, [-1] * n
        last = {}
        for i, c in enumerate(s):
            prv[i] = last.get(c, -1)
            last[c] = i
        last = {}
        for i in range(n - 1, -1, -1):
            nxt[i] = last.get(s[i], n)
            last[s[i]] = i
        dp = [[0] * n for _ in range(n)]  # dp[i][j]: distinct non-empty palindromic subsequences of s[i..j]
        for i in range(n - 1, -1, -1):
            dp[i][i] = 1
            row, below = dp[i], dp[i + 1] if i + 1 < n else None
            for j in range(i + 1, n):
                inner = below[j - 1] if i + 1 <= j - 1 else 0
                if s[i] != s[j]:
                    value = below[j] + row[j - 1] - inner  # inclusion-exclusion
                else:
                    lo, hi = nxt[i], prv[j]  # first and last inner copy of the outer letter
                    if lo > hi:
                        value = 2 * inner + 2  # none inside: also "c" and "cc" are new
                    elif lo == hi:
                        value = 2 * inner + 1  # one inside: "c" was already counted
                    else:
                        between = dp[lo + 1][hi - 1] if lo + 1 <= hi - 1 else 0
                        value = 2 * inner - between  # "c X c" for X between the inner copies was counted
                row[j] = value % mod
        return dp[0][n - 1]

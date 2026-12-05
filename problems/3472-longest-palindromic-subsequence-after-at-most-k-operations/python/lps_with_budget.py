class Solution:
    def longestPalindromicSubsequence(self, s: str, k: int) -> int:
        n = len(s)
        nxt = [[0] * (k + 1) for _ in range(n)]  # row i + 1: best[i+1][j][c]
        for i in range(n - 1, -1, -1):
            cur = [[0] * (k + 1) for _ in range(n)]
            cur[i] = [1] * (k + 1)  # one letter alone
            for j in range(i + 1, n):
                d = abs(ord(s[i]) - ord(s[j]))
                cost = min(d, 26 - d)  # the shorter way round the alphabet
                inner_row = nxt[j - 1] if j - 1 >= i + 1 else None
                row = cur[j]
                for c in range(k + 1):
                    best = max(nxt[j][c], cur[j - 1][c])  # drop the left or the right end
                    if cost <= c:
                        best = max(best, (inner_row[c - cost] if inner_row else 0) + 2)  # match the two ends
                    row[c] = best
            nxt = cur
        return nxt[n - 1][k]

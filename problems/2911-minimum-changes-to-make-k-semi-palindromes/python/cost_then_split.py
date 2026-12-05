class Solution:
    def minimumChanges(self, s: str, k: int) -> int:
        n = len(s)
        cost = [[inf] * (n + 1) for _ in range(n)]  # cost[i][j]: changes to make s[i:j] a semi-palindrome
        for i in range(n):
            for j in range(i + 2, n + 1):  # length 1 can never be a semi-palindrome
                length = j - i
                best = inf
                for d in range(1, length):
                    if length % d:
                        continue
                    changes = 0
                    for r in range(d):  # letters r, r+d, r+2d, ... must form a palindrome
                        part = s[i + r:j:d]
                        changes += sum(part[t] != part[-1 - t] for t in range(len(part) // 2))
                    best = min(best, changes)
                cost[i][j] = best
        dp = [[inf] * (k + 1) for _ in range(n + 1)]  # dp[i][p]: first i letters cut into p pieces
        dp[0][0] = 0
        for i in range(2, n + 1):
            for p in range(1, k + 1):
                for start in range(i - 1):  # the last piece is s[start:i]
                    if dp[start][p - 1] < inf:
                        dp[i][p] = min(dp[i][p], dp[start][p - 1] + cost[start][i])
        return dp[n][k]

class Solution:
    def minimumDeleteSum(self, s1: str, s2: str) -> int:
        a = [ord(c) for c in s1]
        b = [ord(c) for c in s2]
        # dp[j]: cost to make s1[:i] and s2[:j] equal, for the current i; row 0: delete all of s2[:j]
        dp = list(accumulate(b, initial=0))
        for x in a:
            diag = dp[0]  # dp[i - 1][j - 1]
            dp[0] += x
            for j, y in enumerate(b, 1):
                up = dp[j]  # dp[i - 1][j]
                if x == y:
                    dp[j] = diag  # keep both characters
                else:
                    dp[j] = min(up + x, dp[j - 1] + y)  # delete one of them
                diag = up
        return dp[-1]

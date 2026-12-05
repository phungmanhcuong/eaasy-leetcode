class Solution:
    def numberOfWays(self, n: int, x: int, y: int) -> int:
        mod = 1_000_000_007
        m = min(n, x)
        onto = [[0] * (m + 1) for _ in range(n + 1)]  # i performers on k labelled stages, none empty
        onto[0][0] = 1
        for i in range(1, n + 1):
            for k in range(1, min(i, m) + 1):
                # the new performer joins one of the k used stages, or opens one of k new stages
                onto[i][k] = (onto[i - 1][k] + onto[i - 1][k - 1]) * k % mod
        return sum(comb(x, k) * onto[n][k] * pow(y, k, mod) for k in range(1, m + 1)) % mod

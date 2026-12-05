class Solution:
    def maximumAmount(self, coins: List[List[int]]) -> int:
        m, n = len(coins), len(coins[0])
        best = [[[-inf] * 3 for _ in range(n)] for _ in range(m)]  # most money with t neutralisations used

        def before(i: int, j: int, t: int):
            if t < 0:
                return -inf
            if i == 0 and j == 0:
                return 0 if t == 0 else -inf  # start with nothing used
            return max(best[i - 1][j][t] if i else -inf, best[i][j - 1][t] if j else -inf)

        for i in range(m):
            for j in range(n):
                for t in range(3):
                    v = before(i, j, t) + coins[i][j]  # take or lose the coins
                    if coins[i][j] < 0:
                        v = max(v, before(i, j, t - 1))  # or neutralise this robber
                    best[i][j][t] = v
        return max(best[m - 1][n - 1])

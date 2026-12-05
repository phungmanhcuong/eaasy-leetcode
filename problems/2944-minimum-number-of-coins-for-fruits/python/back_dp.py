class Solution:
    def minimumCoins(self, prices: List[int]) -> int:
        n = len(prices)
        cost = [0] * (n + 2)  # cost[i]: buy fruit i (1-based) and get all fruits from i on
        for i in range(n, 0, -1):
            nxt = 0 if 2 * i >= n else min(cost[i + 1:2 * i + 2])  # the next fruit we pay for
            cost[i] = prices[i - 1] + nxt
        return cost[1]  # the first fruit is never free

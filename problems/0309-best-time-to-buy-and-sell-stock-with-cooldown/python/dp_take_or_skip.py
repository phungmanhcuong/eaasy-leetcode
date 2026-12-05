class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        n = len(prices)
        best = [0] * (n + 2)  # best[i]: best profit using days i.. while free to buy on day i
        for i in range(n - 1, -1, -1):
            best[i] = best[i + 1]  # do nothing on day i
            for j in range(i + 1, n):  # buy on day i, sell on day j, be free again on day j + 2
                best[i] = max(best[i], prices[j] - prices[i] + best[j + 2])
        return best[0]

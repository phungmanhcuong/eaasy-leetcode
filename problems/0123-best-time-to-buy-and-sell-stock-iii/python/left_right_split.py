class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        n = len(prices)
        after = [0] * (n + 1)  # after[i]: best single trade within prices[i:]
        highest = 0
        for i in range(n - 1, -1, -1):
            highest = max(highest, prices[i])
            after[i] = max(after[i + 1], highest - prices[i])  # buy on day i, sell at the highest later price
        best = 0
        lowest = inf
        before = 0  # best single trade within prices[:i + 1]
        for i in range(n):
            lowest = min(lowest, prices[i])
            before = max(before, prices[i] - lowest)
            best = max(best, before + after[i])  # first trade ends by day i, second starts on day i or later
        return best

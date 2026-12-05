class Solution:
    def maxProfit(self, k: int, prices: List[int]) -> int:
        n = len(prices)
        prev = [0] * n  # best profit with at most t - 1 transactions in days 0..d
        for _ in range(k):
            cur = [0] * n  # the same with at most t transactions
            best_buy = prev[0] - prices[0]  # best "profit before buying minus the buying price" so far
            for d in range(1, n):
                cur[d] = max(cur[d - 1], best_buy + prices[d])  # rest on day d, or sell on day d
                best_buy = max(best_buy, prev[d] - prices[d])  # buying on day d becomes an option
            prev = cur
        return prev[n - 1]

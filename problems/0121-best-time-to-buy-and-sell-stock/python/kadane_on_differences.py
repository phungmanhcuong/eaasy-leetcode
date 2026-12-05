class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        best = cur = 0  # cur: best profit of a trade that sells today
        for i in range(1, len(prices)):
            cur = max(cur, 0) + prices[i] - prices[i - 1]  # keep holding, or buy yesterday
            best = max(best, cur)
        return best

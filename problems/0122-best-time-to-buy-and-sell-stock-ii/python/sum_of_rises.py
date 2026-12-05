class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        # every rise can be collected: buy the day before, sell the day after
        return sum(max(prices[i] - prices[i - 1], 0) for i in range(1, len(prices)))

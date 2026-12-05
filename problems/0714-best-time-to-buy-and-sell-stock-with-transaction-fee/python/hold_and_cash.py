class Solution:
    def maxProfit(self, prices: List[int], fee: int) -> int:
        cash = 0  # best profit so far while holding no share
        hold = -prices[0]  # best profit so far while holding one share
        for price in prices[1:]:
            # sell today (the fee is paid on selling), or buy today: both from yesterday's values
            cash, hold = max(cash, hold + price - fee), max(hold, cash - price)
        return cash

class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        cash = 0  # best profit so far while holding no share
        hold = -inf  # best profit so far while holding one share
        for price in prices:
            cash, hold = max(cash, hold + price), max(hold, cash - price)  # sell today / buy today
        return cash

class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        buy1 = buy2 = -inf  # best balance after the first / second purchase
        sell1 = sell2 = 0  # best profit after the first / second sale
        for price in prices:
            buy1 = max(buy1, -price)
            sell1 = max(sell1, buy1 + price)
            buy2 = max(buy2, sell1 - price)
            sell2 = max(sell2, buy2 + price)
        return sell2  # includes the cases of one or no trade

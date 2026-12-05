class Solution:
    def maxProfit(self, prices: List[int], fee: int) -> int:
        profit = 0
        buy = prices[0] + fee  # the price that a sale must exceed to make money
        for price in prices[1:]:
            if price + fee < buy:
                buy = price + fee  # a cheaper entry point
            elif price > buy:
                profit += price - buy  # sell here ...
                buy = price  # ... but a later higher price extends the same trade without a new fee
        return profit

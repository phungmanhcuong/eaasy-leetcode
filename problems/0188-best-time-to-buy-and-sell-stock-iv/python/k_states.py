class Solution:
    def maxProfit(self, k: int, prices: List[int]) -> int:
        buy = [-inf] * (k + 1)  # buy[j]: best balance after the j-th purchase
        sell = [0] * (k + 1)  # sell[j]: best profit after the j-th sale (sell[0] = 0: nothing done)
        for price in prices:
            for j in range(1, k + 1):
                buy[j] = max(buy[j], sell[j - 1] - price)  # the j-th purchase follows the (j-1)-th sale
                sell[j] = max(sell[j], buy[j] + price)
        return sell[k]  # sell[j] is non-decreasing in j, so fewer transactions are covered

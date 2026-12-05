class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        hold = -inf  # best balance while holding a share
        sold = 0  # best profit having sold today (tomorrow is the cooldown day)
        rest = 0  # best profit while free to buy
        for price in prices:
            # the right-hand side uses yesterday's values throughout
            hold, sold, rest = max(hold, rest - price), hold + price, max(rest, sold)
        return max(sold, rest)

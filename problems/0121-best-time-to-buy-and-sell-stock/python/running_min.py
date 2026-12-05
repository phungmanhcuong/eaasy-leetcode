class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        lowest = inf  # cheapest price on any earlier day
        best = 0
        for price in prices:
            best = max(best, price - lowest)  # sell today, having bought at the cheapest earlier price
            lowest = min(lowest, price)
        return best

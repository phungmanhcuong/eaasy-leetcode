class Solution:
    def minPrice(self, prices: List[int], discounts: List[int]) -> float:
        p = sorted(prices, reverse=True)
        d = sorted(discounts, reverse=True)
        cents = 100 * sum(p) - sum(x * y for x, y in zip(p, d))  # 100 * the total, kept exact
        return cents / 100

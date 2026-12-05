class Solution:
    def maxSpending(self, values: List[List[int]]) -> int:
        prices = sorted(v for shop in values for v in shop)  # cheapest first
        return sum(p * day for day, p in enumerate(prices, start=1))  # later days multiply by more

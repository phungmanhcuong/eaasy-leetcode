class Solution:
    def maximumBeauty(self, items: List[List[int]], queries: List[int]) -> List[int]:
        items = sorted(items)  # by price
        prices = [p for p, _ in items]
        best = list(accumulate((b for _, b in items), max))  # best beauty among the cheapest items
        res = []
        for q in queries:
            k = bisect_right(prices, q)  # how many items cost at most q
            res.append(best[k - 1] if k else 0)
        return res

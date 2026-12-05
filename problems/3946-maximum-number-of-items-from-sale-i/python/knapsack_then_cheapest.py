class Solution:
    def maximumSaleItems(self, items: List[List[int]], budget: int) -> int:
        max_f = max(f for f, _ in items)
        cheapest = min(p for _, p in items)
        with_factor = [0] * (max_f + 1)
        for f, _ in items:
            with_factor[f] += 1
        divides_count = [0] * (max_f + 1)  # items whose factor is a multiple of f
        for f in range(1, max_f + 1):
            divides_count[f] = sum(with_factor[m] for m in range(f, max_f + 1, f))
        best = [-1] * (budget + 1)  # best value of first copies costing exactly c
        best[0] = 0
        for f, p in items:
            value = divides_count[f]  # the copy itself, plus one free copy of every other multiple
            for c in range(budget, p - 1, -1):
                if best[c - p] >= 0 and best[c - p] + value > best[c]:
                    best[c] = best[c - p] + value
        return max(b + (budget - c) // cheapest for c, b in enumerate(best) if b >= 0)  # rest on the cheapest item

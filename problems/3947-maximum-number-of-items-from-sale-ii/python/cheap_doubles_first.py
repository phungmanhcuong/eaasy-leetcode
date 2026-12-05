class Solution:
    def maximumSaleItems(self, items: List[List[int]], budget: int) -> int:
        max_f = max(f for f, _ in items)
        cheapest = min(p for _, p in items)
        with_factor = [0] * (max_f + 1)
        for f, _ in items:
            with_factor[f] += 1
        multiples = [0] * (max_f + 1)  # items whose factor is a multiple of f
        for f in range(1, max_f + 1):
            multiples[f] = sum(with_factor[f::f])
        left, total = budget, 0
        for f, price in sorted(items, key=lambda it: it[1]):
            if price > 2 * cheapest:
                break  # a 'worth 2' copy here is no better than two cheapest copies
            free = multiples[f] - 1  # other items it can give for free
            take = min(free, left // price)
            total += 2 * take  # each such copy brings one free copy
            left -= take * price
            if take < free:
                break  # out of money for this price and every higher one
        return total + left // cheapest  # the rest at 1 copy each

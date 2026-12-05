class Solution:
    def minCost(self, basket1: List[int], basket2: List[int]) -> int:
        diff = Counter(basket1)
        diff.subtract(Counter(basket2))  # count in basket1 minus count in basket2
        smallest = min(min(basket1), min(basket2))
        extra = []  # copies that must move to the other basket
        for fruit, d in diff.items():
            if d % 2:
                return -1  # an odd total cannot be split evenly
            extra.extend([fruit] * (abs(d) // 2))
        extra.sort()
        # the cheaper half pays for every swap: directly, or twice through the cheapest fruit
        return sum(min(x, 2 * smallest) for x in extra[: len(extra) // 2])

class Solution:
    def minimumCost(self, cost1: int, cost2: int, costBoth: int, need1: int, need2: int) -> int:
        def cost(x: int) -> int:  # x items of the "both" kind
            return x * costBoth + max(0, need1 - x) * cost1 + max(0, need2 - x) * cost2

        return min(cost(x) for x in (0, min(need1, need2), max(need1, need2)))

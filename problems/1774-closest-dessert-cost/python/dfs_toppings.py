class Solution:
    def closestCost(self, baseCosts: List[int], toppingCosts: List[int], target: int) -> int:
        best = baseCosts[0]

        def add(i: int, cost: int) -> None:
            nonlocal best
            if (abs(cost - target), cost) < (abs(best - target), best):
                best = cost  # closer, or equally close and cheaper
            if i == len(toppingCosts) or cost >= target:
                return  # more toppings only move further above the target
            for k in range(3):  # 0, 1 or 2 of this topping
                add(i + 1, cost + k * toppingCosts[i])

        for base in baseCosts:
            add(0, base)
        return best

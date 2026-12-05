class Solution:
    def minimumCost(self, cost: List[int]) -> int:
        return sum(c for k, c in enumerate(sorted(cost, reverse=True)) if k % 3 != 2)  # every third is free

class Solution:
    def minCostClimbingStairs(self, cost: List[int]) -> int:
        @cache
        def from_step(i: int) -> int:
            """Cheapest total to reach the top when standing on step i (its cost still to be paid)."""
            if i >= len(cost):
                return 0  # already at the top
            return cost[i] + min(from_step(i + 1), from_step(i + 2))

        return min(from_step(0), from_step(1))  # the climb may start on step 0 or step 1

class Solution:
    def minCostClimbingStairs(self, cost: List[int]) -> int:
        prev2 = prev1 = 0  # cheapest cost to stand on steps i - 2 and i - 1 (before paying for them)
        for i in range(2, len(cost) + 1):  # i == len(cost) is the top, beyond the last step
            prev2, prev1 = prev1, min(prev1 + cost[i - 1], prev2 + cost[i - 2])
        return prev1

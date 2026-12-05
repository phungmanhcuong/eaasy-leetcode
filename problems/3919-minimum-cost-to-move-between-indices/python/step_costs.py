class Solution:
    def minCost(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        n = len(nums)
        closest = [0] * n
        for x in range(n):
            if x == 0:
                closest[x] = 1
            elif x == n - 1:
                closest[x] = n - 2
            else:  # a tie goes to the smaller index
                closest[x] = x + 1 if nums[x + 1] - nums[x] < nums[x] - nums[x - 1] else x - 1
        right_cost = [0] * n  # cost of the steps 0 -> 1 -> ... -> x
        left_cost = [0] * n  # cost of the steps x -> x - 1 -> ... -> 0
        for x in range(1, n):
            gap = nums[x] - nums[x - 1]
            right_cost[x] = right_cost[x - 1] + (1 if closest[x - 1] == x else gap)
            left_cost[x] = left_cost[x - 1] + (1 if closest[x] == x - 1 else gap)
        return [right_cost[r] - right_cost[l] if l <= r else left_cost[l] - left_cost[r] for l, r in queries]

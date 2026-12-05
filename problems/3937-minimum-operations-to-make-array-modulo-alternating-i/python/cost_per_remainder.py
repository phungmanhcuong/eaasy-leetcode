class Solution:
    def minOperations(self, nums: List[int], k: int) -> int:
        even_cost, odd_cost = [0] * k, [0] * k  # cost to give every even / odd index remainder r
        for i, v in enumerate(nums):
            have = v % k
            costs = even_cost if i % 2 == 0 else odd_cost
            for r in range(k):
                d = abs(have - r)
                costs[r] += min(d, k - d)  # move up or down, whichever is shorter
        return min(even_cost[x] + odd_cost[y] for x in range(k) for y in range(k) if x != y)

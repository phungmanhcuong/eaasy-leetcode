class Solution:
    def twoCitySchedCost(self, costs: List[List[int]]) -> int:
        n = len(costs) // 2
        best = [0] + [inf] * n  # best[a]: cheapest cost for the people seen so far with a of them sent to A
        for i, (cost_a, cost_b) in enumerate(costs):
            for a in range(min(i + 1, n), -1, -1):  # downwards: each person is used once
                to_b = best[a] + cost_b if i + 1 - a <= n else inf  # B must not exceed n either
                to_a = best[a - 1] + cost_a if a > 0 else inf
                best[a] = min(to_a, to_b)
        return best[n]

class Solution:
    def minCost(self, n: int, cost: List[List[int]]) -> int:
        colours = [(a, b) for a in range(3) for b in range(3) if a != b]  # the two houses of a pair differ
        best = {(a, b): cost[0][a] + cost[n - 1][b] for a, b in colours}  # last pair painted (a, b)
        for i in range(1, n // 2):
            best = {(a, b): cost[i][a] + cost[n - 1 - i][b]
                    + min(v for (pa, pb), v in best.items() if pa != a and pb != b)  # neighbours differ too
                    for a, b in colours}
        return min(best.values())

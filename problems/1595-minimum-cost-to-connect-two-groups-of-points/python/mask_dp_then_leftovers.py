class Solution:
    def connectTwoGroups(self, cost: List[List[int]]) -> int:
        m, n = len(cost), len(cost[0])
        cheapest = [min(row[j] for row in cost) for j in range(n)]  # the cheapest edge of each group-2 point
        best = [inf] * (1 << n)  # best[mask]: group-1 points so far, covering exactly `mask` in group 2
        best[0] = 0
        for i in range(m):
            nxt = [inf] * (1 << n)
            for mask, value in enumerate(best):
                if value == inf:
                    continue
                for j in range(n):  # point i takes one edge, to j
                    nm = mask | (1 << j)
                    nxt[nm] = min(nxt[nm], value + cost[i][j])
            best = nxt
        return min(
            value + sum(cheapest[j] for j in range(n) if not mask >> j & 1)  # uncovered points: own cheapest edge
            for mask, value in enumerate(best)
            if value < inf
        )

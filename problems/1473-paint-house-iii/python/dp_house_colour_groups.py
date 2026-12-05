class Solution:
    def minCost(self, houses: List[int], cost: List[List[int]], m: int, n: int, target: int) -> int:
        # best[c][g]: cheapest cost so far with the last house in colour c and g groups
        best = [[inf] * (target + 1) for _ in range(n + 1)]
        for c in range(1, n + 1):  # the first house always starts group 1
            if houses[0] == 0:
                best[c][1] = cost[0][c - 1]
            elif houses[0] == c:
                best[c][1] = 0
        for i in range(1, m):
            nxt = [[inf] * (target + 1) for _ in range(n + 1)]
            for c in range(1, n + 1):
                if houses[i] not in (0, c):
                    continue  # already painted another colour
                paint = cost[i][c - 1] if houses[i] == 0 else 0
                for g in range(1, target + 1):
                    same = best[c][g]  # same colour as the house before: same group
                    other = min(best[pc][g - 1] for pc in range(1, n + 1) if pc != c)  # a new group starts
                    value = min(same, other)
                    if value < inf:
                        nxt[c][g] = value + paint
            best = nxt
        answer = min(best[c][target] for c in range(1, n + 1))
        return -1 if answer == inf else answer

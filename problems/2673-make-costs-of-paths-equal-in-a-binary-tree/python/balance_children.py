class Solution:
    def minIncrements(self, n: int, cost: List[int]) -> int:
        path = cost[:]  # path[i]: cost from node i + 1 down to its leaves (after fixing)
        added = 0
        for v in range(n // 2, 0, -1):  # inner nodes, from the bottom up (1-based)
            left, right = path[2 * v - 1], path[2 * v]
            added += abs(left - right)  # raise the cheaper side to match
            path[v - 1] += max(left, right)
        return added

class Solution:
    def minCostConnectPoints(self, points: List[List[int]]) -> int:
        n = len(points)
        cheapest = [inf] * n  # cheapest link from each point to the tree built so far
        cheapest[0] = 0
        in_tree = [False] * n
        total = 0
        for _ in range(n):
            nxt = min((i for i in range(n) if not in_tree[i]), key=cheapest.__getitem__)  # closest point
            in_tree[nxt] = True
            total += cheapest[nxt]
            x, y = points[nxt]
            for i in range(n):  # the new point may give others a cheaper link
                if not in_tree[i]:
                    cheapest[i] = min(cheapest[i], abs(points[i][0] - x) + abs(points[i][1] - y))
        return total

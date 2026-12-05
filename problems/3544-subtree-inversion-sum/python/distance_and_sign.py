class Solution:
    def subtreeInversionSum(self, edges: List[List[int]], nums: List[int], k: int) -> int:
        n = len(nums)
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        order, parent = [0], [-1] * n  # BFS order: parents before children
        seen = [False] * n
        seen[0] = True
        for v in order:
            for u in adj[v]:
                if not seen[u]:
                    seen[u] = True
                    parent[u] = v
                    order.append(u)
        # child_sum[v][d][s]: sum over children of their best value in state (d, s)
        child_sum = [[[0, 0] for _ in range(k + 1)] for _ in range(n)]
        best = [None] * n
        for v in reversed(order):  # children before parents
            table = [[0, 0] for _ in range(k + 1)]
            for d in range(1, k + 1):  # d: distance to the nearest flipped ancestor, capped at k
                for s in (0, 1):  # s: 1 if an odd number of ancestors flipped
                    sign = -1 if s else 1
                    res = sign * nums[v] + child_sum[v][min(d + 1, k)][s]  # leave v as it is
                    if d == k:  # far enough: v may be flipped
                        res = max(res, -sign * nums[v] + child_sum[v][1][1 - s])
                    table[d][s] = res
            best[v] = table
            p = parent[v]
            if p != -1:
                for d in range(1, k + 1):
                    for s in (0, 1):
                        child_sum[p][d][s] += table[d][s]
        return best[0][k][0]  # the root has no flipped ancestor

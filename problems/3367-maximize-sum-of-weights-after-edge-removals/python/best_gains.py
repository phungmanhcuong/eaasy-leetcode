class Solution:
    def maximizeSumOfWeights(self, edges: List[List[int]], k: int) -> int:
        n = len(edges) + 1
        adj = defaultdict(list)
        for a, b, w in edges:
            adj[a].append((b, w))
            adj[b].append((a, w))
        order, parent, parent_w = [0], [-1] * n, [0] * n  # BFS order: parents before children
        seen = [False] * n
        seen[0] = True
        for v in order:
            for u, w in adj[v]:
                if not seen[u]:
                    seen[u] = True
                    parent[u], parent_w[u] = v, w
                    order.append(u)
        keep, drop = [0] * n, [0] * n  # parent edge kept (room for k - 1) / dropped (room for k)
        base = [0] * n
        gains = [[] for _ in range(n)]
        for v in reversed(order):  # children before parents
            good = sorted((g for g in gains[v] if g > 0), reverse=True)  # the best positive gains
            drop[v] = base[v] + sum(good[:k])
            keep[v] = base[v] + sum(good[:k - 1])
            p = parent[v]
            if p != -1:
                base[p] += drop[v]  # by default the child edge is dropped
                gains[p].append(parent_w[v] + keep[v] - drop[v])  # what keeping it adds
        return drop[0]

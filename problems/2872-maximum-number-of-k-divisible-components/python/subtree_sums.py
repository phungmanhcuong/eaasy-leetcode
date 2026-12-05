class Solution:
    def maxKDivisibleComponents(self, n: int, edges: List[List[int]], values: List[int], k: int) -> int:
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
        total = values[:]
        pieces = 0
        for v in reversed(order):  # children before parents
            if total[v] % k == 0:
                pieces += 1  # cut this subtree off; it passes nothing up
            elif parent[v] != -1:
                total[parent[v]] += total[v]
        return pieces

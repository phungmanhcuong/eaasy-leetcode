class Solution:
    def minCost(self, n: int, colors: str, edges: List[List[int]]) -> int:
        adj = [[] for _ in range(n)]
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)
        parent = [-1] * n
        order, seen = [0], [False] * n
        seen[0] = True
        for v in order:
            for u in adj[v]:
                if not seen[u]:
                    seen[u] = True
                    parent[u] = v
                    order.append(u)
        size = [1] * n
        for v in reversed(order):  # children before parents
            if parent[v] >= 0:
                size[parent[v]] += size[v]
        best = [0] * n  # smallest change over connected sets whose top node is v
        all_blue = sum(size[v] for v in range(n) if colors[v] == "R")  # cost of making every red node blue
        best_change = 0  # the empty set: no red nodes at all
        for v in reversed(order):
            change = -size[v] if colors[v] == "R" else size[v]  # keeping v in the red set
            change += sum(best[u] for u in adj[v] if u != parent[v] and best[u] < 0)  # children's parts that help
            best[v] = change
            best_change = min(best_change, change)
        return all_blue + best_change

class Solution:
    def minTrioDegree(self, n: int, edges: List[List[int]]) -> int:
        adj = [set() for _ in range(n + 1)]
        for u, v in edges:
            adj[u].add(v)
            adj[v].add(u)
        best = inf
        for u, v in edges:
            for w in adj[u] & adj[v]:  # u, v, w form a triangle
                # each node's edges, minus the 2 that stay inside the trio
                best = min(best, len(adj[u]) + len(adj[v]) + len(adj[w]) - 6)
        return -1 if best == inf else best

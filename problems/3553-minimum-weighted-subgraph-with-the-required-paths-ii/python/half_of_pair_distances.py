class Solution:
    def minimumWeight(self, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        n = len(edges) + 1
        adj = defaultdict(list)
        for a, b, w in edges:
            adj[a].append((b, w))
            adj[b].append((a, w))
        parent, depth, dist = [0] * n, [0] * n, [0] * n
        seen = [False] * n
        seen[0] = True
        order = [0]
        for v in order:
            for u, w in adj[v]:
                if not seen[u]:
                    seen[u] = True
                    parent[u], depth[u], dist[u] = v, depth[v] + 1, dist[v] + w
                    order.append(u)
        up = [parent]
        while (1 << len(up)) < n:
            prev = up[-1]
            up.append([prev[prev[v]] for v in range(n)])

        def lca(a: int, b: int) -> int:
            if depth[a] < depth[b]:
                a, b = b, a
            for lv in range(len(up) - 1, -1, -1):
                if depth[a] - (1 << lv) >= depth[b]:
                    a = up[lv][a]  # lift a to b's depth
            if a == b:
                return a
            for lv in range(len(up) - 1, -1, -1):
                if up[lv][a] != up[lv][b]:
                    a, b = up[lv][a], up[lv][b]
            return up[0][a]

        def between(a: int, b: int) -> int:
            return dist[a] + dist[b] - 2 * dist[lca(a, b)]

        return [(between(a, b) + between(b, c) + between(a, c)) // 2  # every edge is counted twice
                for a, b, c in queries]

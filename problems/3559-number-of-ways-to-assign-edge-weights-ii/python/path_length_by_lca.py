class Solution:
    def assignEdgeWeights(self, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        mod = 10**9 + 7
        n = len(edges) + 1
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        parent, depth = [1] * (n + 1), [0] * (n + 1)
        seen = [False] * (n + 1)
        seen[1] = True
        order = [1]
        for v in order:
            for u in adj[v]:
                if not seen[u]:
                    seen[u] = True
                    parent[u], depth[u] = v, depth[v] + 1
                    order.append(u)
        up = [parent]
        while (1 << len(up)) <= n:
            prev = up[-1]
            up.append([prev[prev[v]] for v in range(n + 1)])

        def lca(a: int, b: int) -> int:
            if depth[a] < depth[b]:
                a, b = b, a
            for lv in range(len(up) - 1, -1, -1):
                if depth[a] - (1 << lv) >= depth[b]:
                    a = up[lv][a]
            if a == b:
                return a
            for lv in range(len(up) - 1, -1, -1):
                if up[lv][a] != up[lv][b]:
                    a, b = up[lv][a], up[lv][b]
            return up[0][a]

        res = []
        for a, b in queries:
            length = depth[a] + depth[b] - 2 * depth[lca(a, b)]  # edges on the path
            res.append(pow(2, length - 1, mod) if length else 0)
        return res

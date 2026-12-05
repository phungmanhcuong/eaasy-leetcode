class Solution:
    def findMedian(self, n: int, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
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
        top = len(up) - 1

        def lca(a: int, b: int) -> int:
            if depth[a] < depth[b]:
                a, b = b, a
            for lv in range(top, -1, -1):
                if depth[a] - (1 << lv) >= depth[b]:
                    a = up[lv][a]
            if a == b:
                return a
            for lv in range(top, -1, -1):
                if up[lv][a] != up[lv][b]:
                    a, b = up[lv][a], up[lv][b]
            return up[0][a]

        res = []
        for u, v in queries:
            c = lca(u, v)
            total = dist[u] + dist[v] - 2 * dist[c]
            to_c = dist[u] - dist[c]
            if 2 * to_c >= total:  # the median is on the way up from u
                x = u
                for lv in range(top, -1, -1):
                    y = up[lv][x]
                    if depth[y] >= depth[c] and 2 * (dist[u] - dist[y]) < total:
                        x = y  # still short of half: keep climbing
                res.append(x if 2 * (dist[u] - dist[x]) >= total else up[0][x])
            else:  # the median is on the way down to v
                x = v
                for lv in range(top, -1, -1):
                    y = up[lv][x]
                    if depth[y] >= depth[c] and 2 * (to_c + dist[y] - dist[c]) >= total:
                        x = y  # y is still far enough along: the first such node is higher
                res.append(x)
        return res

class Solution:
    def treeQueries(self, n: int, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        adj = defaultdict(list)
        for a, b, w in edges:
            adj[a].append((b, w))
            adj[b].append((a, w))
        tin, tout = [0] * (n + 1), [0] * (n + 1)  # DFS entry number, last number inside the subtree
        parent, weight_up, depth = [0] * (n + 1), [0] * (n + 1), [0] * (n + 1)
        timer = 1
        tin[1] = 1
        stack = [(1, iter(adj[1]))]
        while stack:
            v, it = stack[-1]
            for u, w in it:
                if u != parent[v]:
                    parent[u], weight_up[u], depth[u] = v, w, depth[v] + w
                    timer += 1
                    tin[u] = timer
                    stack.append((u, iter(adj[u])))
                    break
            else:
                tout[v] = timer
                stack.pop()
        tree = [0] * (n + 2)

        def add(i: int, val: int) -> None:
            while i <= n:
                tree[i] += val
                i += i & -i

        def prefix(i: int) -> int:
            s = 0
            while i:
                s += tree[i]
                i -= i & -i
            return s

        for v in range(1, n + 1):  # start with every root distance
            add(tin[v], depth[v])
            add(tin[v] + 1, -depth[v])
        res = []
        for q in queries:
            if q[0] == 1:
                _, u, v, w = q
                child = u if parent[u] == v else v  # the lower end of the edge
                delta = w - weight_up[child]
                weight_up[child] = w
                add(tin[child], delta)  # everything under child moves by delta
                add(tout[child] + 1, -delta)
            else:
                res.append(prefix(tin[q[1]]))
        return res

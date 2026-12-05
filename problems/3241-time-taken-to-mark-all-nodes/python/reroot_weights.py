class Solution:
    def timeTaken(self, edges: List[List[int]]) -> List[int]:
        n = len(edges) + 1
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)

        def cost(v: int) -> int:
            return 1 if v % 2 else 2  # odd nodes are marked 1 step later, even nodes 2

        order, parent = [0], [-1] * n  # BFS order: parents before children
        seen = [False] * n
        seen[0] = True
        for v in order:
            for u in adj[v]:
                if not seen[u]:
                    seen[u] = True
                    parent[u] = v
                    order.append(u)
        best1, best2, via = [0] * n, [0] * n, [-1] * n  # two longest paths down, and the child of the best
        for v in reversed(order):
            p = parent[v]
            if p == -1:
                continue
            length = best1[v] + cost(v)  # step from p into v, then go down
            if length > best1[p]:
                best2[p], best1[p], via[p] = best1[p], length, v
            elif length > best2[p]:
                best2[p] = length
        up = [0] * n  # longest path that starts at v and first goes to its parent
        for v in order[1:]:
            p = parent[v]
            up[v] = cost(p) + max(up[p], best2[p] if via[p] == v else best1[p])  # p's best path not using v
        return [max(best1[v], up[v]) for v in range(n)]

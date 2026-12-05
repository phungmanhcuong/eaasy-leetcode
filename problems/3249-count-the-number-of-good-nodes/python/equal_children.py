class Solution:
    def countGoodNodes(self, edges: List[List[int]]) -> int:
        n = len(edges) + 1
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
        size = [1] * n
        child_sizes = defaultdict(set)  # node -> the different sizes of its children
        for v in reversed(order):  # children before parents
            p = parent[v]
            if p != -1:
                size[p] += size[v]
                child_sizes[p].add(size[v])
        return sum(1 for v in range(n) if len(child_sizes[v]) <= 1)  # all children the same size

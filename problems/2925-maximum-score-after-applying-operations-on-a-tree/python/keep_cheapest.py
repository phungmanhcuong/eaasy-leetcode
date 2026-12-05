class Solution:
    def maximumScoreAfterOperations(self, edges: List[List[int]], values: List[int]) -> int:
        n = len(values)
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
        child_cost = [0] * n  # sum of keep[child] over the children
        has_child = [False] * n
        keep_root = 0
        for v in reversed(order):  # children before parents
            # keep: the cheapest amount to leave behind so every path below v keeps a node
            keep = min(values[v], child_cost[v]) if has_child[v] else values[v]
            if parent[v] == -1:
                keep_root = keep
            else:
                child_cost[parent[v]] += keep
                has_child[parent[v]] = True
        return sum(values) - keep_root

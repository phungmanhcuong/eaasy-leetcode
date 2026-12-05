class Solution:
    def minEdgeReversals(self, n: int, edges: List[List[int]]) -> List[int]:
        adj = defaultdict(list)  # (neighbour, cost to walk this way: 0 = with the arrow)
        for a, b in edges:
            adj[a].append((b, 0))
            adj[b].append((a, 1))  # against the arrow: must reverse
        order, parent, cost_from_parent = [0], [-1] * n, [0] * n
        seen = [False] * n
        seen[0] = True
        for v in order:  # BFS order from node 0 (the list grows while we walk it)
            for u, c in adj[v]:
                if not seen[u]:
                    seen[u] = True
                    parent[u], cost_from_parent[u] = v, c
                    order.append(u)
        res = [0] * n
        res[0] = sum(cost_from_parent)
        for v in order[1:]:  # parents come before children in BFS order
            # the edge parent -> v flips its meaning: 0 becomes 1 and 1 becomes 0
            res[v] = res[parent[v]] + (1 if cost_from_parent[v] == 0 else -1)
        return res

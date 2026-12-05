class Solution:
    def maxSubgraphScore(self, n: int, edges: List[List[int]], good: List[int]) -> List[int]:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        parent = [-1] * n
        order = [0]  # BFS order: parents before children
        seen = [False] * n
        seen[0] = True
        for v in order:
            for u in adj[v]:
                if not seen[u]:
                    seen[u] = True
                    parent[u] = v
                    order.append(u)
        down = [1 if g else -1 for g in good]  # best part containing v inside v's subtree
        for v in reversed(order):
            if parent[v] != -1 and down[v] > 0:
                down[parent[v]] += down[v]  # a child helps only if it adds something
        best = [0] * n
        for v in order:
            if parent[v] == -1:
                best[v] = down[v]
            else:
                from_parent = best[parent[v]] - max(0, down[v])  # the parent's best without v's part
                best[v] = down[v] + max(0, from_parent)
        return best

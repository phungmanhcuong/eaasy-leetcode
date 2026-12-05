class Solution:
    def minIncrease(self, n: int, edges: List[List[int]], cost: List[int]) -> int:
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
        heaviest = [0] * n  # heaviest path from the node down to a leaf
        raised = 0
        for v in reversed(order):  # children before parents
            kids = [heaviest[u] for u in adj[v] if u != parent[v]]
            top = max(kids, default=0)
            raised += sum(1 for h in kids if h < top)  # too light: raise that child once
            heaviest[v] = cost[v] + top
        return raised

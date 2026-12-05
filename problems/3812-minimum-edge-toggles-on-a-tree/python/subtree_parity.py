class Solution:
    def minimumFlips(self, n: int, edges: List[List[int]], start: str, target: str) -> List[int]:
        adj = defaultdict(list)
        for i, (a, b) in enumerate(edges):
            adj[a].append((b, i))
            adj[b].append((a, i))
        parent, parent_edge = [-1] * n, [-1] * n
        order = [0]  # BFS order: parents before children
        seen = [False] * n
        seen[0] = True
        for v in order:
            for u, i in adj[v]:
                if not seen[u]:
                    seen[u] = True
                    parent[u], parent_edge[u] = v, i
                    order.append(u)
        odd = [int(a != b) for a, b in zip(start, target)]  # 1 if the subtree needs an odd number of flips
        used = []
        for v in reversed(order[1:]):  # children before parents
            if odd[v]:
                used.append(parent_edge[v])  # the edge above v must fix the odd one out
                odd[parent[v]] ^= 1
        if odd[0]:
            return [-1]  # an odd total can never be fixed
        return sorted(used)

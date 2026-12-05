class Solution:
    def interactionCosts(self, n: int, edges: List[List[int]], group: List[int]) -> int:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        total = Counter(group)  # members of each group in the whole tree
        parent = [-1] * n
        order = [0]
        seen = [False] * n
        seen[0] = True
        for v in order:
            for u in adj[v]:
                if not seen[u]:
                    seen[u] = True
                    parent[u] = v
                    order.append(u)
        below = [Counter({group[v]: 1}) for v in range(n)]  # members of each group in v's subtree
        cost = 0
        for v in reversed(order):  # children before parents
            p = parent[v]
            if p != -1:
                for c, k in below[v].items():
                    cost += k * (total[c] - k)  # pairs split by edge (v, p)
                below[p].update(below[v])
        return cost

class Solution:
    def placedCoins(self, edges: List[List[int]], cost: List[int]) -> List[int]:
        n = len(cost)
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
        keep = [[c] for c in cost]  # up to 5 costs per subtree: 2 smallest, 3 largest
        size = [1] * n
        res = [0] * n
        for v in reversed(order):  # children before parents
            vals = sorted(keep[v])
            if len(vals) > 5:
                vals = vals[:2] + vals[-3:]  # only the extremes can be in the best product
            if size[v] < 3:
                res[v] = 1
            else:
                res[v] = max(0, vals[-1] * vals[-2] * vals[-3], vals[0] * vals[1] * vals[-1])
            if parent[v] != -1:
                keep[parent[v]] += vals
                size[parent[v]] += size[v]
        return res

class Solution:
    def minActivationCost(self, edges: List[List[int]], values: List[int]) -> int:
        n = len(values)
        adj = [[] for _ in range(n)]
        for u, v, c in edges:
            adj[u].append((v, c))
            adj[v].append((u, c))
        bit = [bin(x).count("1") & 1 for x in values]  # 1 if the value has an odd number of 1-bits
        parent = [-1] * n
        root_par = [0] * n  # XOR of bits from the root down to the node
        root_par[0] = bit[0]
        order, seen = [0], [False] * n
        seen[0] = True
        for v in order:
            for u, c in adj[v]:
                if not seen[u]:
                    seen[u] = True
                    parent[u] = v
                    root_par[u] = root_par[v] ^ bit[u]
                    order.append(u)
        down = [None] * n  # cheapest distance from v to a subtree node with root-path parity p
        best = inf
        for v in reversed(order):  # children before parents
            cur = [inf, inf]
            cur[root_par[v]] = 0  # v itself
            for c, w in adj[v]:
                if c == parent[v]:
                    continue
                dc = [down[c][0] + w, down[c][1] + w]
                for pc in (0, 1):
                    need = pc ^ bit[v]  # path parity = pc ^ pp ^ bit[v] must be 0
                    best = min(best, dc[pc] + cur[need])
                cur = [min(cur[0], dc[0]), min(cur[1], dc[1])]
            down[v] = cur
        return -1 if best == inf else best

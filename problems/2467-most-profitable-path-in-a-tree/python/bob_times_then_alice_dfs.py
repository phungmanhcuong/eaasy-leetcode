class Solution:
    def mostProfitablePath(self, edges: List[List[int]], bob: int, amount: List[int]) -> int:
        n = len(amount)
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        parent, depth = [-2] * n, [0] * n  # depth: Alice's arrival time at each node
        parent[0] = -1
        order = [0]  # parents before children
        for v in order:
            for u in adj[v]:
                if parent[u] == -2:
                    parent[u], depth[u] = v, depth[v] + 1
                    order.append(u)
        bob_time = [inf] * n  # Bob never visits most nodes
        v, t = bob, 0
        while v != -1:  # Bob walks straight up to the root
            bob_time[v] = t
            v, t = parent[v], t + 1
        profit, best = [0] * n, -inf
        for v in order:
            if depth[v] < bob_time[v]:
                gain = amount[v]  # Alice is first
            elif depth[v] == bob_time[v]:
                gain = amount[v] // 2  # they arrive together and share
            else:
                gain = 0  # Bob already opened this gate
            profit[v] = (profit[parent[v]] if v else 0) + gain
            if v and len(adj[v]) == 1:
                best = max(best, profit[v])  # a leaf: Alice stops here
        return best

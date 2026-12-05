class Solution:
    def maximumPoints(self, edges: List[List[int]], coins: List[int], k: int) -> int:
        H = 15  # after 14 halvings every coin count (<= 10^4) is 0
        n = len(coins)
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
        child_sum = [[0] * (H + 1) for _ in range(n)]  # sum over children of best(child, h)
        best = [None] * n
        for v in reversed(order):  # children before parents
            row = []
            for h in range(H + 1):
                c = coins[v] >> h
                take_all = c - k + child_sum[v][h]  # collect with the k cost; halvings stay as they are
                halve = (c >> 1) + child_sum[v][min(h + 1, H)]  # collect half; one more halving below
                row.append(max(take_all, halve))
            best[v] = row
            if parent[v] != -1:
                for h in range(H + 1):
                    child_sum[parent[v]][h] += row[h]
        return best[0][0]

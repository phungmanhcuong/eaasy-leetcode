class Solution:
    def collectTheCoins(self, coins: List[int], edges: List[List[int]]) -> int:
        n = len(coins)
        adj = defaultdict(set)
        for a, b in edges:
            adj[a].add(b)
            adj[b].add(a)
        alive = set(range(n))
        queue = deque(v for v in range(n) if len(adj[v]) == 1 and not coins[v])
        while queue:  # remove leaves with no coin, again and again
            v = queue.popleft()
            alive.discard(v)
            for u in adj[v]:
                adj[u].discard(v)
                if len(adj[u]) == 1 and not coins[u]:
                    queue.append(u)
            adj[v].clear()
        for _ in range(2):  # coins within 2 steps are collected from further in
            leaves = [v for v in alive if len(adj[v]) == 1]
            for v in leaves:
                alive.discard(v)
                for u in adj[v]:
                    adj[u].discard(v)
                adj[v].clear()
        return max(0, len(alive) - 1) * 2  # every remaining edge is walked there and back

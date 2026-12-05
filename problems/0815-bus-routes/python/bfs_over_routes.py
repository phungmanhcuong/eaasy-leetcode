class Solution:
    def numBusesToDestination(self, routes: List[List[int]], source: int, target: int) -> int:
        if source == target:
            return 0
        stops = [set(route) for route in routes]
        n = len(routes)
        adj = [[] for _ in range(n)]  # routes that share at least one stop
        for i in range(n):
            for j in range(i + 1, n):
                if not stops[i].isdisjoint(stops[j]):
                    adj[i].append(j)
                    adj[j].append(i)
        dist = {r: 1 for r in range(n) if source in stops[r]}  # buses taken when riding this route
        queue = deque(dist)
        while queue:
            r = queue.popleft()
            if target in stops[r]:
                return dist[r]
            for nxt in adj[r]:
                if nxt not in dist:
                    dist[nxt] = dist[r] + 1
                    queue.append(nxt)
        return -1

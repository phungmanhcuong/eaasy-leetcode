class Solution:
    def numBusesToDestination(self, routes: List[List[int]], source: int, target: int) -> int:
        if source == target:
            return 0
        routes_at = defaultdict(list)  # stop -> routes that serve it
        for r, stops in enumerate(routes):
            for stop in stops:
                routes_at[stop].append(r)
        used_route = [False] * len(routes)
        seen_stop = {source}
        queue = deque([(source, 0)])
        while queue:
            stop, buses = queue.popleft()
            for r in routes_at[stop]:
                if used_route[r]:
                    continue  # a route is expanded once: all its stops are already known
                used_route[r] = True
                for nxt in routes[r]:
                    if nxt == target:
                        return buses + 1
                    if nxt not in seen_stop:
                        seen_stop.add(nxt)
                        queue.append((nxt, buses + 1))
        return -1

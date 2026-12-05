class Solution:
    def networkDelayTime(self, times: List[List[int]], n: int, k: int) -> int:
        adj = defaultdict(list)
        for u, v, w in times:
            adj[u].append((v, w))
        dist = {k: 0}
        heap = [(0, k)]  # (distance, node)
        while heap:
            d, u = heappop(heap)
            if d > dist[u]:
                continue  # an outdated entry: u was already settled with a smaller distance
            for v, w in adj[u]:
                if d + w < dist.get(v, inf):
                    dist[v] = d + w
                    heappush(heap, (d + w, v))
        return max(dist.values()) if len(dist) == n else -1  # every node must have been reached

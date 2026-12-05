class Solution:
    def countPaths(self, n: int, roads: List[List[int]]) -> int:
        mod = 1_000_000_007
        adj = defaultdict(list)
        for a, b, t in roads:
            adj[a].append((b, t))
            adj[b].append((a, t))
        dist = [inf] * n
        ways = [0] * n  # shortest routes found to each node
        dist[0], ways[0] = 0, 1
        heap = [(0, 0)]
        while heap:
            d, v = heapq.heappop(heap)
            if d > dist[v]:
                continue  # an old, longer entry
            for u, t in adj[v]:
                if d + t < dist[u]:  # a shorter way: start counting again
                    dist[u], ways[u] = d + t, ways[v]
                    heapq.heappush(heap, (dist[u], u))
                elif d + t == dist[u]:  # another equally short way
                    ways[u] = (ways[u] + ways[v]) % mod
        return ways[n - 1]

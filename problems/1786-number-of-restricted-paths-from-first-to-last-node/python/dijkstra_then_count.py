class Solution:
    def countRestrictedPaths(self, n: int, edges: List[List[int]]) -> int:
        adj = defaultdict(list)
        for a, b, w in edges:
            adj[a].append((b, w))
            adj[b].append((a, w))
        dist = [inf] * (n + 1)  # shortest distance from each node to node n
        dist[n] = 0
        heap = [(0, n)]
        order = []  # nodes from closest to farthest
        while heap:
            d, v = heapq.heappop(heap)
            if d > dist[v]:
                continue
            order.append(v)
            for u, w in adj[v]:
                if d + w < dist[u]:
                    dist[u] = d + w
                    heapq.heappush(heap, (dist[u], u))
        ways = [0] * (n + 1)  # restricted paths from each node to node n
        ways[n] = 1
        for v in order:  # closer nodes are finished first
            ways[v] = (ways[v] + sum(ways[u] for u, _ in adj[v] if dist[u] < dist[v])) % 1_000_000_007
        return ways[1]

class Solution:
    def findAnswer(self, n: int, edges: List[List[int]]) -> List[bool]:
        adj = defaultdict(list)
        for u, v, w in edges:
            adj[u].append((v, w))
            adj[v].append((u, w))

        def dijkstra(src: int) -> List[float]:
            dist = [inf] * n
            dist[src] = 0
            heap = [(0, src)]
            while heap:
                d, v = heapq.heappop(heap)
                if d > dist[v]:
                    continue
                for u, w in adj[v]:
                    if d + w < dist[u]:
                        dist[u] = d + w
                        heapq.heappush(heap, (d + w, u))
            return dist

        start, end = dijkstra(0), dijkstra(n - 1)
        best = start[n - 1]
        if best == inf:
            return [False] * len(edges)  # no path at all
        return [start[u] + w + end[v] == best or start[v] + w + end[u] == best for u, v, w in edges]

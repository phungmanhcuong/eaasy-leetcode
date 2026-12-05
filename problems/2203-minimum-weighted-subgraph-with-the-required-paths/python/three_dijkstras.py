class Solution:
    def minimumWeight(self, n: int, edges: List[List[int]], src1: int, src2: int, dest: int) -> int:
        forward, backward = defaultdict(list), defaultdict(list)
        for a, b, w in edges:
            forward[a].append((b, w))
            backward[b].append((a, w))  # to measure distances *to* dest

        def dijkstra(adj, src):
            dist = [inf] * n
            dist[src] = 0
            heap = [(0, src)]
            while heap:
                d, v = heapq.heappop(heap)
                if d > dist[v]:
                    continue  # an old, longer entry
                for u, w in adj[v]:
                    if d + w < dist[u]:
                        dist[u] = d + w
                        heapq.heappush(heap, (dist[u], u))
            return dist

        a, b, c = dijkstra(forward, src1), dijkstra(forward, src2), dijkstra(backward, dest)
        best = min(a[v] + b[v] + c[v] for v in range(n))  # both paths meet at v, then share the way to dest
        return -1 if best == inf else best

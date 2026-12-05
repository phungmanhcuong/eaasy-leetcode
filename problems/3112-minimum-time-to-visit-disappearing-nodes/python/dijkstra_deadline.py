class Solution:
    def minimumTime(self, n: int, edges: List[List[int]], disappear: List[int]) -> List[int]:
        adj = defaultdict(list)
        for u, v, w in edges:
            adj[u].append((v, w))
            adj[v].append((u, w))
        dist = [-1] * n
        heap = [(0, 0)]  # (time, node)
        while heap:
            t, v = heapq.heappop(heap)
            if dist[v] != -1:
                continue  # already reached earlier
            dist[v] = t
            for u, w in adj[v]:
                if dist[u] == -1 and t + w < disappear[u]:  # it must still be there
                    heapq.heappush(heap, (t + w, u))
        return dist

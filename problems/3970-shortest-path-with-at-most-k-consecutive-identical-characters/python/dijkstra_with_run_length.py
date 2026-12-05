class Solution:
    def shortestPath(self, n: int, edges: List[List[int]], labels: str, k: int) -> int:
        adj = [[] for _ in range(n)]
        for u, v, w in edges:
            adj[u].append((v, w))  # directed
        dist = {(0, 1): 0}  # (node, length of the current run of equal labels)
        pq = [(0, 0, 1)]
        while pq:
            d, v, run = heapq.heappop(pq)
            if d > dist[(v, run)]:
                continue
            if v == n - 1:
                return d  # the first time we reach the end is the cheapest
            for u, w in adj[v]:
                next_run = run + 1 if labels[u] == labels[v] else 1
                if next_run > k:
                    continue  # too many equal labels in a row
                nd = d + w
                if nd < dist.get((u, next_run), inf):
                    dist[(u, next_run)] = nd
                    heapq.heappush(pq, (nd, u, next_run))
        return -1

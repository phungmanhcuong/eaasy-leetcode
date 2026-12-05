class Graph:
    def __init__(self, n: int, edges: List[List[int]]):
        self.adj = [[] for _ in range(n)]
        for e in edges:
            self.addEdge(e)

    def addEdge(self, edge: List[int]) -> None:
        a, b, cost = edge
        self.adj[a].append((b, cost))  # directed

    def shortestPath(self, node1: int, node2: int) -> int:
        dist = {node1: 0}
        heap = [(0, node1)]
        while heap:
            d, v = heapq.heappop(heap)
            if v == node2:
                return d  # the first time it leaves the heap, its distance is final
            if d > dist[v]:
                continue
            for u, w in self.adj[v]:
                if d + w < dist.get(u, inf):
                    dist[u] = d + w
                    heapq.heappush(heap, (d + w, u))
        return -1

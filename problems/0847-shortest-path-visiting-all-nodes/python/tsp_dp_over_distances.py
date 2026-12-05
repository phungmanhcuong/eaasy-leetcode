class Solution:
    def shortestPathLength(self, graph: List[List[int]]) -> int:
        n = len(graph)
        dist = [[inf] * n for _ in range(n)]
        for u in range(n):
            dist[u][u] = 0
            for v in graph[u]:
                dist[u][v] = 1
        for k in range(n):  # Floyd-Warshall
            for i in range(n):
                for j in range(n):
                    if dist[i][k] + dist[k][j] < dist[i][j]:
                        dist[i][j] = dist[i][k] + dist[k][j]
        # best[mask][v]: shortest walk that has visited exactly the nodes in mask (as stops) and ends at v
        best = [[inf] * n for _ in range(1 << n)]
        for v in range(n):
            best[1 << v][v] = 0
        for mask in range(1, 1 << n):
            row = best[mask]
            for v in range(n):
                if row[v] == inf:
                    continue
                for w in range(n):
                    if not mask >> w & 1:  # go to an unvisited stop along a shortest route
                        nxt = mask | 1 << w
                        if row[v] + dist[v][w] < best[nxt][w]:
                            best[nxt][w] = row[v] + dist[v][w]
        return min(best[(1 << n) - 1])

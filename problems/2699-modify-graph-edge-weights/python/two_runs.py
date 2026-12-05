class Solution:
    def modifiedGraphEdges(self, n: int, edges: List[List[int]], source: int, destination: int,
                           target: int) -> List[List[int]]:
        big = 2 * 10**9
        edges = [e[:] for e in edges]
        adj = [[] for _ in range(n)]  # (neighbour, edge index)
        for i, (a, b, _) in enumerate(edges):
            adj[a].append((b, i))
            adj[b].append((a, i))

        def dijkstra(first, delta):
            dist = [inf] * n
            dist[source] = 0
            done = [False] * n
            for _ in range(n):  # dense Dijkstra: n is small
                x = min((v for v in range(n) if not done[v]), key=lambda v: dist[v])
                done[x] = True
                for y, i in adj[x]:
                    w = edges[i][2]
                    if w == -1:
                        if first is None:
                            w = 1  # first run: unknown edges count as 1
                        else:
                            # just long enough that source -> x -> y -> destination costs exactly target
                            w = max(1, min(big, delta + first[y] - dist[x]))
                            edges[i][2] = w  # fixed from now on
                    dist[y] = min(dist[y], dist[x] + w)
            return dist

        first = dijkstra(None, 0)
        if first[destination] > target:
            return []  # even the shortest choice is too long
        second = dijkstra(first, target - first[destination])
        if second[destination] != target:
            return []  # known edges alone already give a shorter path
        return [[a, b, big if w == -1 else w] for a, b, w in edges]  # unused unknown edges: harmless

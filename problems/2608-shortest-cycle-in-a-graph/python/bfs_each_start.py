class Solution:
    def findShortestCycle(self, n: int, edges: List[List[int]]) -> int:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        best = inf
        for s in range(n):
            dist, parent = {s: 0}, {s: -1}
            queue = deque([s])
            while queue:
                v = queue.popleft()
                for u in adj[v]:
                    if u not in dist:
                        dist[u], parent[u] = dist[v] + 1, v
                        queue.append(u)
                    elif u != parent[v]:
                        best = min(best, dist[u] + dist[v] + 1)  # a second way back: a cycle
        return -1 if best == inf else best

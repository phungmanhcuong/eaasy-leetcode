class Solution:
    def specialNodes(self, n: int, edges: List[List[int]], x: int, y: int, z: int) -> int:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)

        def bfs(s: int) -> List[int]:
            dist = [-1] * n
            dist[s] = 0
            queue = deque([s])
            while queue:
                v = queue.popleft()
                for u in adj[v]:
                    if dist[u] == -1:
                        dist[u] = dist[v] + 1
                        queue.append(u)
            return dist

        dx, dy, dz = bfs(x), bfs(y), bfs(z)
        count = 0
        for d in zip(dx, dy, dz):
            a, b, c = sorted(d)
            count += a * a + b * b == c * c
        return count

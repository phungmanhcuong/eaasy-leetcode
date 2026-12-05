class Solution:
    def minimumDiameterAfterMerge(self, edges1: List[List[int]], edges2: List[List[int]]) -> int:
        def diameter(edges: List[List[int]]) -> int:
            n = len(edges) + 1
            adj = defaultdict(list)
            for a, b in edges:
                adj[a].append(b)
                adj[b].append(a)

            def bfs(start: int):
                dist = {start: 0}
                queue = deque([start])
                far = start
                while queue:
                    v = queue.popleft()
                    if dist[v] > dist[far]:
                        far = v
                    for u in adj[v]:
                        if u not in dist:
                            dist[u] = dist[v] + 1
                            queue.append(u)
                return far, dist[far]

            end, _ = bfs(0)  # the farthest node from any node is one end of a longest path
            return bfs(end)[1]

        d1, d2 = diameter(edges1), diameter(edges2)
        across = (d1 + 1) // 2 + (d2 + 1) // 2 + 1  # centre to far end, the new edge, centre to far end
        return max(d1, d2, across)

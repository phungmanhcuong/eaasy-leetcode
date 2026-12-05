class Solution:
    def maxTargetNodes(self, edges1: List[List[int]], edges2: List[List[int]], k: int) -> List[int]:
        def within_all(edges, d):
            """For every node, how many nodes are within distance d (0 if d < 0)."""
            n = len(edges) + 1
            if d < 0:
                return [0] * n
            adj = defaultdict(list)
            for a, b in edges:
                adj[a].append(b)
                adj[b].append(a)
            res = []
            for s in range(n):
                dist = {s: 0}
                queue = deque([s])
                while queue:
                    v = queue.popleft()
                    if dist[v] == d:
                        continue  # do not go further than d
                    for u in adj[v]:
                        if u not in dist:
                            dist[u] = dist[v] + 1
                            queue.append(u)
                res.append(len(dist))
            return res

        best2 = max(within_all(edges2, k - 1))  # the new edge already uses 1 step
        return [c + best2 for c in within_all(edges1, k)]  # connect node i to the best node of tree 2

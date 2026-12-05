class Solution:
    def findMinHeightTrees(self, n: int, edges: List[List[int]]) -> List[int]:
        adj = [[] for _ in range(n)]
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)

        def farthest(start: int) -> Tuple[int, List[int]]:
            """Breadth-first search from start; returns the last node reached and the parent of every node."""
            parent = [-2] * n  # -2: not visited
            parent[start] = -1
            queue = deque([start])
            last = start
            while queue:
                last = queue.popleft()
                for u in adj[last]:
                    if parent[u] == -2:
                        parent[u] = last
                        queue.append(u)
            return last, parent

        a, _ = farthest(0)  # one end of a longest path
        b, parent = farthest(a)  # the other end; parent leads from b back to a
        path = []
        v = b
        while v != -1:
            path.append(v)
            v = parent[v]
        mid = len(path) // 2
        return [path[mid]] if len(path) % 2 else [path[mid - 1], path[mid]]

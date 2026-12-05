class Solution:
    def assignEdgeWeights(self, edges: List[List[int]]) -> int:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        depth = {1: 0}
        queue = deque([1])
        while queue:
            v = queue.popleft()
            for u in adj[v]:
                if u not in depth:
                    depth[u] = depth[v] + 1
                    queue.append(u)
        return pow(2, max(depth.values()) - 1, 10**9 + 7)  # half of the 2^L weight choices are odd

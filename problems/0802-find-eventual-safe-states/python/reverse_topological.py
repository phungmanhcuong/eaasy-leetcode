class Solution:
    def eventualSafeNodes(self, graph: List[List[int]]) -> List[int]:
        n = len(graph)
        reversed_adj = [[] for _ in range(n)]
        out_degree = [len(edges) for edges in graph]  # out-edges not yet known to lead to a safe node
        for u, edges in enumerate(graph):
            for v in edges:
                reversed_adj[v].append(u)
        queue = deque(u for u in range(n) if out_degree[u] == 0)  # terminal nodes are safe
        safe = [False] * n
        while queue:
            v = queue.popleft()
            safe[v] = True
            for u in reversed_adj[v]:
                out_degree[u] -= 1
                if out_degree[u] == 0:
                    queue.append(u)  # every edge out of u leads to a safe node
        return [u for u in range(n) if safe[u]]

class Solution:
    def findMinHeightTrees(self, n: int, edges: List[List[int]]) -> List[int]:
        if n == 1:
            return [0]
        adj = [[] for _ in range(n)]
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        degree = [len(nb) for nb in adj]
        leaves = [v for v in range(n) if degree[v] == 1]
        remaining = n
        while remaining > 2:  # the centre is one node or two adjacent nodes
            remaining -= len(leaves)
            nxt = []
            for leaf in leaves:
                for u in adj[leaf]:
                    degree[u] -= 1
                    if degree[u] == 1:
                        nxt.append(u)  # u has become a leaf of the trimmed tree
            leaves = nxt
        return leaves

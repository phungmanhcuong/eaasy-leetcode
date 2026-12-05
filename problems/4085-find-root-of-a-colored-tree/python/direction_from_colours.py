class Solution:
    def findColoredRoot(self, edges: List[List[int]], colors: str) -> int:
        nxt = {"R": "B", "B": "W", "W": "R"}
        n = len(colors)
        into, degree = [0] * n, [0] * n  # edges pointing into each node (from its parent)
        for u, v in edges:
            degree[u] += 1
            degree[v] += 1
            if nxt[colors[u]] == colors[v]:
                into[v] += 1  # u must be v's parent
            elif nxt[colors[v]] == colors[u]:
                into[u] += 1  # v must be u's parent
            else:
                return -1  # no root makes this edge fit the colour pattern
        roots = [i for i in range(n) if into[i] == 0]
        if len(roots) != 1 or any(x > 1 for x in into):
            return -1  # each node needs exactly one parent, except the root
        root = roots[0]
        return root if degree[root] <= 2 else -1  # the root's neighbours are all its children

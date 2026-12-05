class Solution:
    def countSubTrees(self, n: int, edges: List[List[int]], labels: str) -> List[int]:
        adj = defaultdict(list)
        for a, b in edges:  # edges have no fixed direction
            adj[a].append(b)
            adj[b].append(a)
        parent = {0: None}
        order, stack = [], [0]
        while stack:  # parents before children
            v = stack.pop()
            order.append(v)
            for u in adj[v]:
                if u not in parent:
                    parent[u] = v
                    stack.append(u)
        count = [[0] * 26 for _ in range(n)]  # count[v][c]: nodes with letter c in the subtree of v
        res = [0] * n
        for v in reversed(order):  # children before parents
            c = ord(labels[v]) - 97
            count[v][c] += 1
            res[v] = count[v][c]
            if parent[v] is not None:
                p = count[parent[v]]
                for i, x in enumerate(count[v]):
                    p[i] += x  # pass the counts up
        return res

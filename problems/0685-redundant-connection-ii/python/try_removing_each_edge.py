class Solution:
    def findRedundantDirectedConnection(self, edges: List[List[int]]) -> List[int]:
        n = len(edges)

        def is_rooted_tree(skip: int) -> bool:
            parent = [0] * (n + 1)
            children = defaultdict(list)
            for i, (u, v) in enumerate(edges):
                if i == skip:
                    continue
                if parent[v]:
                    return False  # a node with two parents
                parent[v] = u
                children[u].append(v)
            roots = [v for v in range(1, n + 1) if not parent[v]]
            if len(roots) != 1:
                return False  # no root (a cycle) or several
            reached = 0
            stack = roots
            while stack:
                u = stack.pop()
                reached += 1
                stack.extend(children[u])  # every node has one parent, so nothing is pushed twice
            return reached == n

        for skip in range(n - 1, -1, -1):  # the last removable edge wins
            if is_rooted_tree(skip):
                return edges[skip]
        return []

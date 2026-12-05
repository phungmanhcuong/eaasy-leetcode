class Solution:
    def findRedundantDirectedConnection(self, edges: List[List[int]]) -> List[int]:
        n = len(edges)
        parent_of = [0] * (n + 1)
        first = second = None  # the earlier and the later edge into the node with two parents
        skip = -1
        for i, (u, v) in enumerate(edges):
            if parent_of[v]:
                first, second, skip = [parent_of[v], v], [u, v], i
            else:
                parent_of[v] = u

        root = list(range(n + 1))

        def find(x: int) -> int:
            while root[x] != x:
                root[x] = root[root[x]]
                x = root[x]
            return x

        for i, (u, v) in enumerate(edges):
            if i == skip:
                continue  # pretend the later candidate is the one removed
            a, b = find(u), find(v)
            if a == b:
                # a cycle remains: with two candidates the earlier one is to blame; otherwise this closing edge
                return first if first else [u, v]
            root[b] = a
        return second  # removing the later candidate left a tree

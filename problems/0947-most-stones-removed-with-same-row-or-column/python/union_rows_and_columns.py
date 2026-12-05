class Solution:
    def removeStones(self, stones: List[List[int]]) -> int:
        parent = {}

        def find(x: int) -> int:
            parent.setdefault(x, x)
            root = x
            while parent[root] != root:
                root = parent[root]
            while parent[x] != root:  # path compression
                parent[x], x = root, parent[x]
            return root

        for r, c in stones:
            # rows are the nodes 0..10000, columns the nodes 10001..20001: a stone joins its row and column
            parent[find(r)] = find(c + 10001)
        return len(stones) - len({find(r) for r, _ in stones})  # each component can be reduced to one stone

class Solution:
    def minimumCost(self, n: int, edges: List[List[int]], query: List[List[int]]) -> List[int]:
        parent = list(range(n))
        and_ = [-1] * n  # AND of all edges in the group (only valid at the root); -1 = no edge yet

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for u, v, w in edges:
            a, b = find(u), find(v)
            if a != b:
                parent[a] = b
                and_[b] &= and_[a]
            and_[b] &= w  # this edge belongs to the group
        res = []
        for s, t in query:
            if s == t:
                res.append(0)
            elif find(s) != find(t):
                res.append(-1)  # no walk at all
            else:
                res.append(and_[find(s)])  # walk over every edge of the group
        return res

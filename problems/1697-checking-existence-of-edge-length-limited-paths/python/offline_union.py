class Solution:
    def distanceLimitedPathsExist(self, n: int, edgeList: List[List[int]], queries: List[List[int]]) -> List[bool]:
        parent = list(range(n))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        edges = sorted(edgeList, key=lambda e: e[2])  # shortest edges first
        res = [False] * len(queries)
        e = 0
        for qi in sorted(range(len(queries)), key=lambda i: queries[i][2]):  # smallest limits first
            p, q, limit = queries[qi]
            while e < len(edges) and edges[e][2] < limit:  # every edge allowed for this limit
                parent[find(edges[e][0])] = find(edges[e][1])
                e += 1
            res[qi] = find(p) == find(q)
        return res

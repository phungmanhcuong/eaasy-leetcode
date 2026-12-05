class Solution:
    def minTime(self, n: int, edges: List[List[int]], k: int) -> int:
        parent = list(range(n))

        def find(v: int) -> int:
            while parent[v] != v:
                parent[v] = parent[parent[v]]
                v = parent[v]
            return v

        groups = n
        for u, v, t in sorted(edges, key=lambda e: -e[2]):  # latest first
            a, b = find(u), find(v)
            if a == b:
                continue  # joins nothing new
            if groups == k:
                return t  # keeping this edge would leave fewer than k groups
            parent[a] = b
            groups -= 1
        return 0  # even with every edge there are at least k groups

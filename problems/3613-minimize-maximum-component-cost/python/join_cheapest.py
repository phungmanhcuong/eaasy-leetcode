class Solution:
    def minCost(self, n: int, edges: List[List[int]], k: int) -> int:
        parent = list(range(n))

        def find(v: int) -> int:
            while parent[v] != v:
                parent[v] = parent[parent[v]]
                v = parent[v]
            return v

        groups, answer = n, 0
        for u, v, w in sorted(edges, key=lambda e: e[2]):  # cheapest first
            if groups <= k:
                break  # few enough groups already
            a, b = find(u), find(v)
            if a != b:
                parent[a] = b
                groups -= 1
                answer = w  # the heaviest edge needed so far
        return answer

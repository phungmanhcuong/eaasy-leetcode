class Solution:
    def numberOfGoodPaths(self, vals: List[int], edges: List[List[int]]) -> int:
        n = len(vals)
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        parent = list(range(n))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        by_value = defaultdict(list)
        for v, x in enumerate(vals):
            by_value[x].append(v)
        paths = n  # every node alone is a good path
        for x in sorted(by_value):  # smallest values first
            for v in by_value[x]:
                for u in adj[v]:
                    if vals[u] <= x:
                        parent[find(u)] = find(v)  # u was already added: join the groups
            per_group = Counter(find(v) for v in by_value[x])  # nodes of this value in each group
            paths += sum(c * (c - 1) // 2 for c in per_group.values())  # any two of them form a good path
        return paths

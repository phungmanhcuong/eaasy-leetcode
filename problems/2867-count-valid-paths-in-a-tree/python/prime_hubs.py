class Solution:
    def countPaths(self, n: int, edges: List[List[int]]) -> int:
        prime = [False, False] + [True] * (n - 1)
        for i in range(2, isqrt(n) + 1):
            if prime[i]:
                prime[i * i:: i] = [False] * len(prime[i * i:: i])
        parent = list(range(n + 1))
        size = [1] * (n + 1)

        def find(x):
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
            if not prime[a] and not prime[b]:
                ra, rb = find(a), find(b)  # join non-prime neighbours into one piece
                if ra != rb:
                    parent[ra] = rb
                    size[rb] += size[ra]
        total = 0
        for p in range(2, n + 1):
            if not prime[p]:
                continue
            before = 0  # nodes in the pieces around p seen so far
            for v in adj[p]:
                if not prime[v]:
                    s = size[find(v)]
                    total += s + s * before  # paths ending at p, and paths through p to earlier pieces
                    before += s
        return total

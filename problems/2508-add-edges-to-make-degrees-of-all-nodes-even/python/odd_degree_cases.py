class Solution:
    def isPossible(self, n: int, edges: List[List[int]]) -> bool:
        adj = defaultdict(set)
        for a, b in edges:
            adj[a].add(b)
            adj[b].add(a)
        odd = [v for v in range(1, n + 1) if len(adj[v]) % 2]
        if not odd:
            return True
        if len(odd) == 2:
            a, b = odd
            if b not in adj[a]:
                return True  # join them directly
            return any(c not in (a, b) and a not in adj[c] and b not in adj[c]  # or both to a third node
                       for c in range(1, n + 1))
        if len(odd) == 4:
            a, b, c, d = odd
            free = lambda x, y: y not in adj[x]
            return (free(a, b) and free(c, d)) or (free(a, c) and free(b, d)) or (free(a, d) and free(b, c))
        return False  # two edges fix at most four odd nodes

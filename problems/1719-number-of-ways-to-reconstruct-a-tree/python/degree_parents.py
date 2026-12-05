class Solution:
    def checkWays(self, pairs: List[List[int]]) -> int:
        adj = defaultdict(set)  # node -> every node it must be ancestor-related to
        for a, b in pairs:
            adj[a].add(b)
            adj[b].add(a)
        nodes = sorted(adj, key=lambda v: -len(adj[v]))  # most connected first
        if len(adj[nodes[0]]) != len(nodes) - 1:
            return 0  # the root must be an ancestor of everyone
        ways = 1
        for x in nodes[1:]:
            dx = len(adj[x])
            candidates = [y for y in adj[x] if len(adj[y]) >= dx]
            if not candidates:
                return 0
            parent = min(candidates, key=lambda y: len(adj[y]))  # the smallest degree >= x's
            if not adj[x] <= adj[parent] | {parent}:
                return 0  # everyone related to x must also be related to its parent
            if len(adj[parent]) == dx:
                ways = 2  # parent and child have the same relations: they could swap places
        return ways

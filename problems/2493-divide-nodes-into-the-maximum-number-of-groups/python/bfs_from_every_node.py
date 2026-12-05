class Solution:
    def magnificentSets(self, n: int, edges: List[List[int]]) -> int:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)

        def levels_from(s: int) -> int:
            """Number of BFS levels from s, or -1 if two neighbours land on the same level."""
            level = {s: 0}
            q = deque([s])
            while q:
                v = q.popleft()
                for u in adj[v]:
                    if u not in level:
                        level[u] = level[v] + 1
                        q.append(u)
                    elif level[u] == level[v]:
                        return -1
            return max(level.values()) + 1

        part = {}  # which connected part each node is in
        for s in range(1, n + 1):
            if s not in part:
                part[s] = s
                q = deque([s])
                while q:
                    for u in adj[q.popleft()]:
                        if u not in part:
                            part[u] = s
                            q.append(u)
        best = Counter()  # the most groups found for each part
        for s in range(1, n + 1):
            levels = levels_from(s)
            if levels < 0:
                return -1  # an odd cycle: neighbours would need the same group
            best[part[s]] = max(best[part[s]], levels)
        return sum(best.values())

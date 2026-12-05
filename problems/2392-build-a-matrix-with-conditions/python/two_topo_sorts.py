class Solution:
    def buildMatrix(self, k: int, rowConditions: List[List[int]], colConditions: List[List[int]]) -> List[List[int]]:
        def order(rules):
            """Position of each number in a topological order of the rules, or None if there is a cycle."""
            nxt = defaultdict(list)
            indegree = [0] * (k + 1)
            for a, b in rules:
                nxt[a].append(b)
                indegree[b] += 1
            ready = deque(v for v in range(1, k + 1) if indegree[v] == 0)
            pos = {}
            while ready:
                v = ready.popleft()
                pos[v] = len(pos)
                for u in nxt[v]:
                    indegree[u] -= 1
                    if indegree[u] == 0:
                        ready.append(u)
            return pos if len(pos) == k else None

        row, col = order(rowConditions), order(colConditions)
        if row is None or col is None:
            return []  # a cycle: the rules contradict each other
        grid = [[0] * k for _ in range(k)]
        for v in range(1, k + 1):
            grid[row[v]][col[v]] = v
        return grid

class Solution:
    def shortestPathLength(self, graph: List[List[int]]) -> int:
        n = len(graph)
        full = (1 << n) - 1
        seen = {(v, 1 << v) for v in range(n)}  # the walk may start anywhere
        queue = deque((v, 1 << v, 0) for v in range(n))  # (node, mask of visited nodes, steps)
        while queue:
            node, mask, steps = queue.popleft()
            if mask == full:
                return steps
            for nxt in graph[node]:
                state = (nxt, mask | 1 << nxt)
                if state not in seen:  # the same node may be revisited, but not with the same visited set
                    seen.add(state)
                    queue.append((state[0], state[1], steps + 1))
        return -1

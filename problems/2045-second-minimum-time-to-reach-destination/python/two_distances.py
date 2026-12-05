class Solution:
    def secondMinimum(self, n: int, edges: List[List[int]], time: int, change: int) -> int:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        first = [inf] * (n + 1)  # fewest edges to each node
        second = [inf] * (n + 1)  # the next larger number of edges
        first[1] = 0
        queue = deque([(1, 0)])
        while queue:
            v, d = queue.popleft()
            for u in adj[v]:
                if d + 1 < first[u]:
                    first[u] = d + 1
                    queue.append((u, d + 1))
                elif first[u] < d + 1 < second[u]:  # strictly more than the shortest
                    second[u] = d + 1
                    queue.append((u, d + 1))
        t = 0
        for _ in range(second[n]):  # walk that many edges
            if (t // change) % 2:
                t = (t // change + 1) * change  # red: wait for green
            t += time
        return t

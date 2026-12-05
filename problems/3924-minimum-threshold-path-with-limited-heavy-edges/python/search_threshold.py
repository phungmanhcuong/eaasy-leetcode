class Solution:
    def minimumThreshold(self, n: int, edges: List[List[int]], source: int, target: int, k: int) -> int:
        adj = [[] for _ in range(n)]
        for u, v, w in edges:
            adj[u].append((v, w))
            adj[v].append((u, w))
        values = sorted({0} | {w for _, _, w in edges})  # possible answers, increasing

        def heavy_needed(threshold: int) -> float:
            """Fewest heavy edges on a path from source to target (0-1 BFS); inf if unreachable."""
            dist = [inf] * n
            dist[source] = 0
            dq = deque([source])
            while dq:
                x = dq.popleft()
                for y, w in adj[x]:
                    c = 1 if w > threshold else 0  # heavy edges cost 1
                    if dist[x] + c < dist[y]:
                        dist[y] = dist[x] + c
                        if c == 0:
                            dq.appendleft(y)
                        else:
                            dq.append(y)
            return dist[target]

        if heavy_needed(values[-1]) > k:
            return -1  # even with every edge light there is no path
        lo, hi = 0, len(values) - 1
        while lo < hi:
            mid = (lo + hi) // 2
            if heavy_needed(values[mid]) <= k:
                hi = mid
            else:
                lo = mid + 1
        return values[lo]

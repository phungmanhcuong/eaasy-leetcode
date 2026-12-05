class Solution:
    def maxPartitionFactor(self, points: List[List[int]]) -> int:
        n = len(points)
        if n == 2:
            return 0  # each group has one point: no pairs inside
        dist = [[abs(a[0] - b[0]) + abs(a[1] - b[1]) for b in points] for a in points]

        def two_colourable(d: int) -> bool:
            """Can pairs closer than d always be split into different groups?"""
            colour = [-1] * n
            for s in range(n):
                if colour[s] != -1:
                    continue
                colour[s] = 0
                queue = deque([s])
                while queue:
                    u = queue.popleft()
                    for v in range(n):
                        if v == u or dist[u][v] >= d:
                            continue  # far enough apart: no rule
                        if colour[v] == -1:
                            colour[v] = 1 - colour[u]
                            queue.append(v)
                        elif colour[v] == colour[u]:
                            return False  # two close points forced into one group
            return True

        cand = sorted({dist[i][j] for i in range(n) for j in range(i + 1, n)})  # the answer is one of these
        lo, hi = 0, len(cand) - 1
        while lo < hi:
            mid = (lo + hi + 1) // 2
            if two_colourable(cand[mid]):
                lo = mid
            else:
                hi = mid - 1
        return cand[lo]

class Solution:
    def minTimeToReach(self, moveTime: List[List[int]]) -> int:
        m, n = len(moveTime), len(moveTime[0])
        best = [[inf] * n for _ in range(m)]
        best[0][0] = 0
        heap = [(0, 0, 0)]
        while heap:
            t, r, c = heapq.heappop(heap)
            if t > best[r][c]:
                continue
            cost = 1 if (r + c) % 2 == 0 else 2  # moves alternate 1, 2, 1, 2, ...
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < m and 0 <= nc < n:
                    nt = max(t, moveTime[nr][nc]) + cost
                    if nt < best[nr][nc]:
                        best[nr][nc] = nt
                        heapq.heappush(heap, (nt, nr, nc))
        return best[m - 1][n - 1]

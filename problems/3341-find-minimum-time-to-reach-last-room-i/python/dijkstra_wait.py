class Solution:
    def minTimeToReach(self, moveTime: List[List[int]]) -> int:
        m, n = len(moveTime), len(moveTime[0])
        best = [[inf] * n for _ in range(m)]
        best[0][0] = 0
        heap = [(0, 0, 0)]  # (time, row, column)
        while heap:
            t, r, c = heapq.heappop(heap)
            if t > best[r][c]:
                continue
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < m and 0 <= nc < n:
                    nt = max(t, moveTime[nr][nc]) + 1  # wait until the room opens, then step
                    if nt < best[nr][nc]:
                        best[nr][nc] = nt
                        heapq.heappush(heap, (nt, nr, nc))
        return best[m - 1][n - 1]

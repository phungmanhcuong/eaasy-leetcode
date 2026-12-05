class Solution:
    def minimumTime(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        if grid[0][1] > 1 and grid[1][0] > 1:
            return -1  # stuck at the start: no cell to step back and forth with
        dist = [[inf] * n for _ in range(m)]
        dist[0][0] = 0
        heap = [(0, 0, 0)]  # (time, row, col)
        while heap:
            t, r, c = heapq.heappop(heap)
            if t > dist[r][c]:
                continue
            if (r, c) == (m - 1, n - 1):
                return t
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < m and 0 <= nc < n:
                    arrive = t + 1
                    if arrive < grid[nr][nc]:
                        wait = grid[nr][nc] - arrive  # spend it stepping back and forth, 2 seconds a round
                        arrive = grid[nr][nc] + wait % 2  # an odd gap costs one extra second
                    if arrive < dist[nr][nc]:
                        dist[nr][nc] = arrive
                        heapq.heappush(heap, (arrive, nr, nc))
        return -1

class Solution:
    def minimumObstacles(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        dist = [[inf] * n for _ in range(m)]
        dist[0][0] = 0
        dq = deque([(0, 0)])
        while dq:
            r, c = dq.popleft()
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < m and 0 <= nc < n:
                    d = dist[r][c] + grid[nr][nc]  # an obstacle costs 1 to remove
                    if d < dist[nr][nc]:
                        dist[nr][nc] = d
                        if grid[nr][nc] == 0:
                            dq.appendleft((nr, nc))  # free move: handle it first
                        else:
                            dq.append((nr, nc))
        return dist[m - 1][n - 1]

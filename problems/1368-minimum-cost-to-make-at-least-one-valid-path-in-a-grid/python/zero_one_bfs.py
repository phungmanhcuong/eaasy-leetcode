class Solution:
    def minCost(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        dirs = [(0, 1), (0, -1), (1, 0), (-1, 0)]  # signs 1..4: right, left, down, up
        cost = [[inf] * n for _ in range(m)]
        cost[0][0] = 0
        dq = deque([(0, 0)])
        while dq:
            r, c = dq.popleft()
            for k, (dr, dc) in enumerate(dirs, 1):
                nr, nc = r + dr, c + dc
                if 0 <= nr < m and 0 <= nc < n:
                    step = 0 if grid[r][c] == k else 1  # following the arrow is free
                    if cost[r][c] + step < cost[nr][nc]:
                        cost[nr][nc] = cost[r][c] + step
                        if step == 0:
                            dq.appendleft((nr, nc))  # free moves are handled first
                        else:
                            dq.append((nr, nc))
        return cost[m - 1][n - 1]

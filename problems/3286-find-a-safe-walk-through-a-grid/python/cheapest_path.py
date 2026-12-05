class Solution:
    def findSafeWalk(self, grid: List[List[int]], health: int) -> bool:
        m, n = len(grid), len(grid[0])
        cost = [[inf] * n for _ in range(m)]
        cost[0][0] = grid[0][0]  # the start cell counts too
        dq = deque([(0, 0)])
        while dq:
            r, c = dq.popleft()
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < m and 0 <= nc < n:
                    w = grid[nr][nc]  # 1 = unsafe cell
                    if cost[r][c] + w < cost[nr][nc]:
                        cost[nr][nc] = cost[r][c] + w
                        if w == 0:
                            dq.appendleft((nr, nc))  # free step: look at it first
                        else:
                            dq.append((nr, nc))
        return health - cost[m - 1][n - 1] >= 1

class Solution:
    def maximumMinutes(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        steps = ((1, 0), (-1, 0), (0, 1), (0, -1))
        fire = [[inf] * n for _ in range(m)]  # the minute fire reaches each cell
        queue = deque()
        for r in range(m):
            for c in range(n):
                if grid[r][c] == 1:
                    fire[r][c] = 0
                    queue.append((r, c))
        while queue:  # fire spreads one cell per minute
            r, c = queue.popleft()
            for dr, dc in steps:
                nr, nc = r + dr, c + dc
                if 0 <= nr < m and 0 <= nc < n and grid[nr][nc] != 2 and fire[nr][nc] == inf:
                    fire[nr][nc] = fire[r][c] + 1
                    queue.append((nr, nc))

        def can_escape(wait: int) -> bool:
            if wait >= fire[0][0]:
                return False
            seen = {(0, 0)}
            q = deque([(0, 0, wait)])
            while q:
                r, c, t = q.popleft()
                for dr, dc in steps:
                    nr, nc, nt = r + dr, c + dc, t + 1  # nt: the minute the person arrives
                    if not (0 <= nr < m and 0 <= nc < n) or grid[nr][nc] == 2 or (nr, nc) in seen:
                        continue
                    if (nr, nc) == (m - 1, n - 1):
                        if nt <= fire[nr][nc]:
                            return True  # arriving together with the fire is allowed at the safehouse
                        continue
                    if nt < fire[nr][nc]:  # elsewhere the person must be strictly earlier
                        seen.add((nr, nc))
                        q.append((nr, nc, nt))
            return False

        if can_escape(10**9):
            return 10**9  # the fire never cuts the way
        lo, hi = -1, m * n
        while lo < hi:  # the longest wait that still works
            mid = (lo + hi + 1) // 2
            if can_escape(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo

class Solution:
    def hasValidPath(self, grid: List[List[int]]) -> bool:
        # directions: 0 up, 1 right, 2 down, 3 left; which sides each street piece 1..6 opens to
        opens = {1: {1, 3}, 2: {0, 2}, 3: {3, 2}, 4: {1, 2}, 5: {3, 0}, 6: {1, 0}}
        step = [(-1, 0), (0, 1), (1, 0), (0, -1)]
        m, n = len(grid), len(grid[0])
        seen = {(0, 0)}
        queue = deque([(0, 0)])
        while queue:
            r, c = queue.popleft()
            if (r, c) == (m - 1, n - 1):
                return True
            for d in opens[grid[r][c]]:
                nr, nc = r + step[d][0], c + step[d][1]
                if 0 <= nr < m and 0 <= nc < n and (nr, nc) not in seen:
                    if (d + 2) % 4 in opens[grid[nr][nc]]:  # the neighbour must open back toward us
                        seen.add((nr, nc))
                        queue.append((nr, nc))
        return False

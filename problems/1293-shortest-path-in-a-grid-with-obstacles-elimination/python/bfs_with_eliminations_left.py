class Solution:
    def shortestPath(self, grid: List[List[int]], k: int) -> int:
        m, n = len(grid), len(grid[0])
        if k >= m + n - 2:
            return m + n - 2  # enough budget to walk straight through anything
        best_left = [[-1] * n for _ in range(m)]  # most eliminations left when reaching each cell
        best_left[0][0] = k
        frontier = [(0, 0, k)]
        steps = 0
        while frontier:
            nxt = []
            for r, c, left in frontier:
                if (r, c) == (m - 1, n - 1):
                    return steps
                for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= nr < m and 0 <= nc < n:
                        remaining = left - grid[nr][nc]  # stepping on an obstacle uses one elimination
                        if remaining > best_left[nr][nc]:  # only worth it with more budget than before
                            best_left[nr][nc] = remaining
                            nxt.append((nr, nc, remaining))
            frontier = nxt
            steps += 1
        return -1

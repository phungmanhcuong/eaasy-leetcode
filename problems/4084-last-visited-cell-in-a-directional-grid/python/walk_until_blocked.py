class Solution:
    def lastVisitedCell(self, grid: List[List[str]]) -> List[int]:
        m, n = len(grid), len(grid[0])
        step = {"L": (0, -1), "R": (0, 1), "U": (-1, 0), "D": (1, 0)}
        seen = {(0, 0)}
        r = c = 0
        while True:
            dr, dc = step[grid[r][c]]
            nr, nc = r + dr, c + dc
            if not (0 <= nr < m and 0 <= nc < n) or (nr, nc) in seen:
                return [r, c]  # the move is not made
            seen.add((nr, nc))
            r, c = nr, nc

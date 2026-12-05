class Solution:
    def uniquePathsIII(self, grid: List[List[int]]) -> int:
        rows, cols = len(grid), len(grid[0])
        to_visit = sum(v != -1 for row in grid for v in row)  # every non-obstacle cell, start and end included
        start = next((r, c) for r in range(rows) for c in range(cols) if grid[r][c] == 1)
        blocked = [[v == -1 for v in row] for row in grid]  # obstacles and cells already on the path

        def walk(r: int, c: int, remaining: int) -> int:
            if not (0 <= r < rows and 0 <= c < cols) or blocked[r][c]:
                return 0
            if grid[r][c] == 2:
                return 1 if remaining == 1 else 0  # the end must be the last unvisited cell
            blocked[r][c] = True  # mark as used
            count = (
                walk(r + 1, c, remaining - 1)
                + walk(r - 1, c, remaining - 1)
                + walk(r, c + 1, remaining - 1)
                + walk(r, c - 1, remaining - 1)
            )
            blocked[r][c] = False  # undo
            return count

        return walk(start[0], start[1], to_visit)

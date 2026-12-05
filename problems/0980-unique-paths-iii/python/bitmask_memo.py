class Solution:
    def uniquePathsIII(self, grid: List[List[int]]) -> int:
        rows, cols = len(grid), len(grid[0])
        full = 0  # the set of all non-obstacle cells
        start = 0
        for r in range(rows):
            for c in range(cols):
                if grid[r][c] != -1:
                    full |= 1 << (r * cols + c)
                if grid[r][c] == 1:
                    start = r * cols + c

        @cache
        def count(cell: int, visited: int) -> int:
            """Ways to finish from `cell` when the cells in `visited` (including `cell`) are on the path."""
            r, c = divmod(cell, cols)
            if grid[r][c] == 2:
                return 1 if visited == full else 0
            total = 0
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < rows and 0 <= nc < cols and grid[nr][nc] != -1:
                    bit = 1 << (nr * cols + nc)
                    if not visited & bit:
                        total += count(nr * cols + nc, visited | bit)
            return total

        return count(start, 1 << start)

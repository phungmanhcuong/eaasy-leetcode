class Solution:
    def minDays(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])

        def islands() -> int:
            seen, count = set(), 0
            for r in range(m):
                for c in range(n):
                    if grid[r][c] and (r, c) not in seen:
                        count += 1
                        seen.add((r, c))
                        stack = [(r, c)]
                        while stack:
                            y, x = stack.pop()
                            for ny, nx in ((y + 1, x), (y - 1, x), (y, x + 1), (y, x - 1)):
                                if 0 <= ny < m and 0 <= nx < n and grid[ny][nx] and (ny, nx) not in seen:
                                    seen.add((ny, nx))
                                    stack.append((ny, nx))
            return count

        if islands() != 1:
            return 0  # already not one island
        for r in range(m):
            for c in range(n):
                if grid[r][c]:
                    grid[r][c] = 0  # try removing this cell
                    broken = islands() != 1
                    grid[r][c] = 1
                    if broken:
                        return 1
        return 2  # two cells can always cut off a corner of the island

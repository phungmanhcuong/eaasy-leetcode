class Solution:
    def findMaxFish(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        seen = set()
        best = 0
        for r in range(m):
            for c in range(n):
                if grid[r][c] == 0 or (r, c) in seen:
                    continue
                fish, stack = 0, [(r, c)]
                seen.add((r, c))
                while stack:  # the whole group of water cells
                    a, b = stack.pop()
                    fish += grid[a][b]
                    for x, y in ((a + 1, b), (a - 1, b), (a, b + 1), (a, b - 1)):
                        if 0 <= x < m and 0 <= y < n and grid[x][y] and (x, y) not in seen:
                            seen.add((x, y))
                            stack.append((x, y))
                best = max(best, fish)
        return best

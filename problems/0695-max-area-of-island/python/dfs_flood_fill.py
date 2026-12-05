class Solution:
    def maxAreaOfIsland(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        seen = [[False] * n for _ in range(m)]
        best = 0
        for r in range(m):
            for c in range(n):
                if grid[r][c] != 1 or seen[r][c]:
                    continue
                count = 0
                stack = [(r, c)]
                seen[r][c] = True  # mark when pushing: no cell enters the stack twice
                while stack:
                    cr, cc = stack.pop()
                    count += 1
                    for nr, nc in ((cr + 1, cc), (cr - 1, cc), (cr, cc + 1), (cr, cc - 1)):
                        if 0 <= nr < m and 0 <= nc < n and grid[nr][nc] == 1 and not seen[nr][nc]:
                            seen[nr][nc] = True
                            stack.append((nr, nc))
                best = max(best, count)
        return best

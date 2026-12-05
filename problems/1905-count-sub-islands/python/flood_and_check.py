class Solution:
    def countSubIslands(self, grid1: List[List[int]], grid2: List[List[int]]) -> int:
        m, n = len(grid2), len(grid2[0])
        seen = set()
        count = 0
        for r in range(m):
            for c in range(n):
                if grid2[r][c] and (r, c) not in seen:
                    inside = True  # every cell so far is land in grid1 too
                    seen.add((r, c))
                    stack = [(r, c)]
                    while stack:
                        y, x = stack.pop()
                        if not grid1[y][x]:
                            inside = False  # keep going anyway, to mark the whole island
                        for ny, nx in ((y + 1, x), (y - 1, x), (y, x + 1), (y, x - 1)):
                            if 0 <= ny < m and 0 <= nx < n and grid2[ny][nx] and (ny, nx) not in seen:
                                seen.add((ny, nx))
                                stack.append((ny, nx))
                    count += inside
        return count

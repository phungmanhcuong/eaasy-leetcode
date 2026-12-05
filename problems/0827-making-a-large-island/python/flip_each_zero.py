class Solution:
    def largestIsland(self, grid: List[List[int]]) -> int:
        n = len(grid)

        def area_from(sr: int, sc: int) -> int:
            seen = {(sr, sc)}
            stack = [(sr, sc)]
            while stack:
                r, c = stack.pop()
                for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= nr < n and 0 <= nc < n and grid[nr][nc] == 1 and (nr, nc) not in seen:
                        seen.add((nr, nc))
                        stack.append((nr, nc))
            return len(seen)

        best = 0
        any_water = False
        for r in range(n):
            for c in range(n):
                if grid[r][c] == 0:
                    any_water = True
                    grid[r][c] = 1
                    best = max(best, area_from(r, c))  # the island that contains the flipped cell
                    grid[r][c] = 0
        return best if any_water else n * n

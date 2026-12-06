class Solution:
    def hitBricks(self, grid: List[List[int]], hits: List[List[int]]) -> List[int]:
        m, n = len(grid), len(grid[0])
        g = [row[:] for row in grid]

        def drop_loose() -> int:
            """Removes every brick not connected to the top row and returns how many fell."""
            stable = {(0, c) for c in range(n) if g[0][c] == 1}  # reachable from the top row
            stack = list(stable)
            while stack:
                r, c = stack.pop()
                for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= nr < m and 0 <= nc < n and g[nr][nc] == 1 and (nr, nc) not in stable:
                        stable.add((nr, nc))
                        stack.append((nr, nc))
            fallen = 0
            for r in range(m):
                for c in range(n):
                    if g[r][c] == 1 and (r, c) not in stable:
                        g[r][c] = 0  # it falls and disappears
                        fallen += 1
            return fallen

        drop_loose()  # bricks that are loose from the start fall before any hit; they are not counted
        res = []
        for hr, hc in hits:
            if g[hr][hc] == 0:
                res.append(0)
                continue
            g[hr][hc] = 0
            res.append(drop_loose())
        return res

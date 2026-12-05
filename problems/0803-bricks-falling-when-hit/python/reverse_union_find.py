class Solution:
    def hitBricks(self, grid: List[List[int]], hits: List[List[int]]) -> List[int]:
        m, n = len(grid), len(grid[0])
        roof = m * n  # a virtual node joined to every brick of the top row
        parent = list(range(m * n + 1))
        size = [1] * (m * n + 1)

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        def union(a: int, b: int) -> None:
            ra, rb = find(a), find(b)
            if ra != rb:
                parent[ra] = rb
                size[rb] += size[ra]

        g = [row[:] for row in grid]
        for r, c in hits:
            g[r][c] = 0  # the wall after all hits

        def connect(r: int, c: int) -> None:
            cell = r * n + c
            if r == 0:
                union(cell, roof)
            for nr, nc in ((r - 1, c), (r + 1, c), (r, c - 1), (r, c + 1)):
                if 0 <= nr < m and 0 <= nc < n and g[nr][nc] == 1:
                    union(cell, nr * n + nc)

        for r in range(m):
            for c in range(n):
                if g[r][c] == 1:
                    connect(r, c)
        res = [0] * len(hits)
        for i in range(len(hits) - 1, -1, -1):  # put the bricks back, last hit first
            r, c = hits[i]
            if grid[r][c] == 0:
                continue  # there never was a brick
            before = size[find(roof)]
            g[r][c] = 1
            connect(r, c)
            after = size[find(roof)]
            res[i] = max(0, after - before - 1)  # newly stable bricks, not counting the restored one
        return res

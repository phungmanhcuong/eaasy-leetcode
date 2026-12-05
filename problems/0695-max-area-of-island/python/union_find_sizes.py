class Solution:
    def maxAreaOfIsland(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        parent = list(range(m * n))
        size = [1] * (m * n)

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        def union(a: int, b: int) -> None:
            ra, rb = find(a), find(b)
            if ra == rb:
                return
            if size[ra] < size[rb]:  # attach the smaller tree under the larger
                ra, rb = rb, ra
            parent[rb] = ra
            size[ra] += size[rb]

        best = 0
        for r in range(m):
            for c in range(n):
                if grid[r][c] == 0:
                    continue
                cell = r * n + c
                # join with the land cells already processed: above and to the left
                if r > 0 and grid[r - 1][c] == 1:
                    union(cell, cell - n)
                if c > 0 and grid[r][c - 1] == 1:
                    union(cell, cell - 1)
                best = max(best, size[find(cell)])
        return best

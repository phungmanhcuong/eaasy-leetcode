class Solution:
    def numIslands(self, grid: List[List[str]]) -> int:
        m, n = len(grid), len(grid[0])
        parent = list(range(m * n))
        groups = sum(row.count("1") for row in grid)  # every land cell starts as its own island

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]  # path halving
                x = parent[x]
            return x

        for r in range(m):
            for c in range(n):
                if grid[r][c] != "1":
                    continue
                cell = r * n + c
                # looking down and right covers every adjacent pair once
                for nr, nc in ((r + 1, c), (r, c + 1)):
                    if nr < m and nc < n and grid[nr][nc] == "1":
                        a, b = find(cell), find(nr * n + nc)
                        if a != b:
                            parent[a] = b
                            groups -= 1  # two islands became one
        return groups

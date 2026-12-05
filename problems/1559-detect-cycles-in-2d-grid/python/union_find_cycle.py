class Solution:
    def containsCycle(self, grid: List[List[str]]) -> bool:
        m, n = len(grid), len(grid[0])
        parent = list(range(m * n))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        def union(a: int, b: int) -> bool:
            """Joins the two groups; False if they were already one group (this link closes a cycle)."""
            ra, rb = find(a), find(b)
            if ra == rb:
                return False
            parent[ra] = rb
            return True

        for r in range(m):
            for c in range(n):
                # each link between two neighbours is looked at once: to the right and downward
                if c + 1 < n and grid[r][c] == grid[r][c + 1] and not union(r * n + c, r * n + c + 1):
                    return True
                if r + 1 < m and grid[r][c] == grid[r + 1][c] and not union(r * n + c, (r + 1) * n + c):
                    return True
        return False

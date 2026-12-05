class Solution:
    def regionsBySlashes(self, grid: List[str]) -> int:
        n = len(grid)
        parent = list(range(4 * n * n))  # per cell: 0 = top, 1 = right, 2 = bottom, 3 = left triangle

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        def union(a: int, b: int) -> None:
            parent[find(a)] = find(b)

        for r in range(n):
            for c in range(n):
                base = 4 * (r * n + c)
                ch = grid[r][c]
                if ch != "/":  # ' ' or '\': top joins right, bottom joins left
                    union(base, base + 1)
                    union(base + 2, base + 3)
                if ch != "\\":  # ' ' or '/': top joins left, bottom joins right
                    union(base, base + 3)
                    union(base + 1, base + 2)
                if r + 1 < n:
                    union(base + 2, 4 * ((r + 1) * n + c))  # bottom with the top of the cell below
                if c + 1 < n:
                    union(base + 1, 4 * (r * n + c + 1) + 3)  # right with the left of the cell to the right
        return sum(find(i) == i for i in range(4 * n * n))

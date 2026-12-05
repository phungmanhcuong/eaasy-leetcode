class Solution:
    def minimumSum(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])

        def box(r1: int, r2: int, c1: int, c2: int) -> int:
            """Area of the smallest rectangle covering the 1s in rows r1..r2, columns c1..c2 (0 if none)."""
            cells = [(i, j) for i in range(r1, r2 + 1) for j in range(c1, c2 + 1) if grid[i][j]]
            if not cells:
                return 0
            rows = [i for i, _ in cells]
            cols = [j for _, j in cells]
            return (max(rows) - min(rows) + 1) * (max(cols) - min(cols) + 1)

        best = inf
        for i in range(m - 1):
            for j in range(i + 1, m - 1):  # three strips across
                best = min(best, box(0, i, 0, n - 1) + box(i + 1, j, 0, n - 1) + box(j + 1, m - 1, 0, n - 1))
        for i in range(n - 1):
            for j in range(i + 1, n - 1):  # three strips down
                best = min(best, box(0, m - 1, 0, i) + box(0, m - 1, i + 1, j) + box(0, m - 1, j + 1, n - 1))
        for i in range(m - 1):  # one cut across, then split the top or the bottom
            for c in range(n - 1):
                best = min(best, box(0, i, 0, c) + box(0, i, c + 1, n - 1) + box(i + 1, m - 1, 0, n - 1))
                best = min(best, box(0, i, 0, n - 1) + box(i + 1, m - 1, 0, c) + box(i + 1, m - 1, c + 1, n - 1))
        for c in range(n - 1):  # one cut down, then split the left or the right
            for i in range(m - 1):
                best = min(best, box(0, i, 0, c) + box(i + 1, m - 1, 0, c) + box(0, m - 1, c + 1, n - 1))
                best = min(best, box(0, m - 1, 0, c) + box(0, i, c + 1, n - 1) + box(i + 1, m - 1, c + 1, n - 1))
        return best

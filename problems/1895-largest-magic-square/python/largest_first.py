class Solution:
    def largestMagicSquare(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        row = [[0, *accumulate(r)] for r in grid]  # row[r][c]: sum of grid[r][:c]
        col = [[0, *accumulate(grid[r][c] for r in range(m))] for c in range(n)]  # col[c][r]: sum of first r cells

        def magic(r: int, c: int, k: int) -> bool:
            target = row[r][c + k] - row[r][c]
            if any(row[r + i][c + k] - row[r + i][c] != target for i in range(k)):
                return False
            if any(col[c + i][r + k] - col[c + i][r] != target for i in range(k)):
                return False
            d1 = sum(grid[r + i][c + i] for i in range(k))
            d2 = sum(grid[r + i][c + k - 1 - i] for i in range(k))
            return d1 == target == d2

        for k in range(min(m, n), 1, -1):  # the first size that works is the answer
            if any(magic(r, c, k) for r in range(m - k + 1) for c in range(n - k + 1)):
                return k
        return 1  # a single cell is always magic

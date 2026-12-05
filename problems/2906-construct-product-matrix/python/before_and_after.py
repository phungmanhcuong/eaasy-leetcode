class Solution:
    def constructProductMatrix(self, grid: List[List[int]]) -> List[List[int]]:
        mod = 12345
        n, m = len(grid), len(grid[0])
        flat = [v for row in grid for v in row]
        res = [1] * (n * m)
        before = 1  # product of all cells before this one
        for i, v in enumerate(flat):
            res[i] = before
            before = before * v % mod
        after = 1  # product of all cells after this one
        for i in range(n * m - 1, -1, -1):
            res[i] = res[i] * after % mod
            after = after * flat[i] % mod
        return [res[r * m:(r + 1) * m] for r in range(n)]

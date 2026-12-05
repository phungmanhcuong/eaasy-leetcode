class Solution:
    def distanceSum(self, m: int, n: int, k: int) -> int:
        mod = 10**9 + 7
        row_part = sum(d * (m - d) for d in range(1, m))  # sum over pairs of rows of their distance
        col_part = sum(d * (n - d) for d in range(1, n))
        all_pairs = row_part * n * n + col_part * m * m  # every pair of cells, any columns / rows
        return all_pairs % mod * comb(m * n - 2, k - 2) % mod

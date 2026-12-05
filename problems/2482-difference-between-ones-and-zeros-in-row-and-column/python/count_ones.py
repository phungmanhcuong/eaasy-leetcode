class Solution:
    def onesMinusZeros(self, grid: List[List[int]]) -> List[List[int]]:
        m, n = len(grid), len(grid[0])
        row_ones = [sum(row) for row in grid]
        col_ones = [sum(col) for col in zip(*grid)]
        # ones - zeros in a line of length L with x ones is 2x - L
        return [[(2 * row_ones[r] - n) + (2 * col_ones[c] - m) for c in range(n)] for r in range(m)]

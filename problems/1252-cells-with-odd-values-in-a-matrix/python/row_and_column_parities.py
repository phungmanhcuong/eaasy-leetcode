class Solution:
    def oddCells(self, m: int, n: int, indices: List[List[int]]) -> int:
        odd_row = [False] * m
        odd_col = [False] * n
        for r, c in indices:
            odd_row[r] = not odd_row[r]
            odd_col[c] = not odd_col[c]
        rows, cols = sum(odd_row), sum(odd_col)
        # a cell's value is (row increments) + (column increments): odd iff exactly one of them is odd
        return rows * (n - cols) + (m - rows) * cols

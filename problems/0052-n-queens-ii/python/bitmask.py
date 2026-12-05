class Solution:
    def totalNQueens(self, n: int) -> int:
        full = (1 << n) - 1

        def count(cols: int, diag: int, anti: int) -> int:
            if cols == full:
                return 1  # every column is used: n queens are placed
            total = 0
            free = ~(cols | diag | anti) & full  # columns allowed in this row
            while free:
                bit = free & -free
                free ^= bit
                total += count(cols | bit, ((diag | bit) << 1) & full, (anti | bit) >> 1)
            return total

        return count(0, 0, 0)

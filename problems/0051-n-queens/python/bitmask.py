class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        res = []
        queen_bits = []
        full = (1 << n) - 1

        def place(cols: int, diag: int, anti: int) -> None:
            """cols: used columns; diag / anti: columns attacked in the current row along the two diagonals."""
            if len(queen_bits) == n:
                res.append(["." * (b.bit_length() - 1) + "Q" + "." * (n - b.bit_length()) for b in queen_bits])
                return
            free = ~(cols | diag | anti) & full  # the columns still allowed in this row
            while free:
                bit = free & -free  # lowest free column
                free ^= bit
                queen_bits.append(bit)
                place(cols | bit, ((diag | bit) << 1) & full, (anti | bit) >> 1)
                queen_bits.pop()

        place(0, 0, 0)
        return res

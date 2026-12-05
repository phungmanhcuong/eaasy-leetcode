class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        res = []
        queen_col = []  # queen_col[r] is the column of the queen in row r
        cols, diag, anti = set(), set(), set()

        def place(row: int) -> None:
            if row == n:
                res.append(["." * c + "Q" + "." * (n - c - 1) for c in queen_col])
                return
            for col in range(n):
                d = row - col  # constant along a "\" diagonal
                a = row + col  # constant along a "/" diagonal
                if col in cols or d in diag or a in anti:
                    continue
                cols.add(col)
                diag.add(d)
                anti.add(a)
                queen_col.append(col)
                place(row + 1)
                queen_col.pop()
                cols.remove(col)
                diag.remove(d)
                anti.remove(a)

        place(0)
        return res

class Solution:
    def solveSudoku(self, board: List[List[str]]) -> None:
        def allowed(r: int, c: int, d: str) -> bool:
            for k in range(9):
                if board[r][k] == d or board[k][c] == d:
                    return False
                if board[r // 3 * 3 + k // 3][c // 3 * 3 + k % 3] == d:  # the k-th cell of the box
                    return False
            return True

        def solve(pos: int) -> bool:
            """Fills the cells from index pos (row-major, 0..80) on; True when the board is complete."""
            if pos == 81:
                return True
            r, c = divmod(pos, 9)
            if board[r][c] != ".":
                return solve(pos + 1)
            for d in "123456789":
                if allowed(r, c, d):
                    board[r][c] = d
                    if solve(pos + 1):
                        return True
                    board[r][c] = "."
            return False

        solve(0)

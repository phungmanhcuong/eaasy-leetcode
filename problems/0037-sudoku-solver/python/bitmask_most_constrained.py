class Solution:
    def solveSudoku(self, board: List[List[str]]) -> None:
        rows = [0] * 9  # bit d set: digit d + 1 is used in that row
        cols = [0] * 9
        boxes = [0] * 9

        def flip(r: int, c: int, d: int) -> None:
            bit = 1 << d
            rows[r] ^= bit
            cols[c] ^= bit
            boxes[r // 3 * 3 + c // 3] ^= bit

        for r in range(9):
            for c in range(9):
                if board[r][c] != ".":
                    flip(r, c, int(board[r][c]) - 1)

        def solve() -> bool:
            # pick the empty cell with the fewest possible digits
            best = None
            best_count = 10
            for r in range(9):
                for c in range(9):
                    if board[r][c] != ".":
                        continue
                    mask = ~(rows[r] | cols[c] | boxes[r // 3 * 3 + c // 3]) & 0x1FF  # free digits
                    count = bin(mask).count("1")
                    if count < best_count:
                        best_count, best = count, (r, c, mask)
            if best is None:
                return True  # no empty cell: solved
            r, c, mask = best
            while mask:
                bit = mask & -mask  # lowest set bit
                d = bit.bit_length() - 1
                board[r][c] = str(d + 1)
                flip(r, c, d)
                if solve():
                    return True
                flip(r, c, d)  # undo
                mask ^= bit
            board[r][c] = "."
            return False  # best_count == 0 lands here at once: a dead end

        solve()

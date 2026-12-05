class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        rows = [0] * 9  # bit d of rows[r] is set when digit d + 1 was seen in row r
        cols = [0] * 9
        boxes = [0] * 9
        for r in range(9):
            for c in range(9):
                if board[r][c] == ".":
                    continue
                bit = 1 << (int(board[r][c]) - 1)
                b = r // 3 * 3 + c // 3  # boxes are numbered 0..8, row by row
                if (rows[r] | cols[c] | boxes[b]) & bit:
                    return False
                rows[r] |= bit
                cols[c] |= bit
                boxes[b] |= bit
        return True

class Solution:
    def countBattleships(self, board: List[List[str]]) -> int:
        count = 0
        for r, row in enumerate(board):
            for c, cell in enumerate(row):
                if cell != "X":
                    continue
                part_above = r > 0 and board[r - 1][c] == "X"
                part_left = c > 0 and row[c - 1] == "X"
                if not part_above and not part_left:
                    count += 1  # the first cell of a ship: nothing of it lies above or to the left
        return count

class Solution:
    def tictactoe(self, moves: List[List[int]]) -> str:
        rows, cols = [0] * 3, [0] * 3
        diagonal = anti_diagonal = 0
        for i, (r, c) in enumerate(moves):
            mark = 1 if i % 2 == 0 else -1  # A plays first
            rows[r] += mark
            cols[c] += mark
            if r == c:
                diagonal += mark
            if r + c == 2:
                anti_diagonal += mark
            if 3 in (abs(rows[r]), abs(cols[c]), abs(diagonal), abs(anti_diagonal)):
                return "A" if mark == 1 else "B"  # three of the same mark on one line
        return "Draw" if len(moves) == 9 else "Pending"

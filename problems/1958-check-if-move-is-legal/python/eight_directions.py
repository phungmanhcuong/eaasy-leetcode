class Solution:
    def checkMove(self, board: List[List[str]], rMove: int, cMove: int, color: str) -> bool:
        other = "W" if color == "B" else "B"
        for dr in (-1, 0, 1):
            for dc in (-1, 0, 1):
                if dr == dc == 0:
                    continue
                r, c, between = rMove + dr, cMove + dc, 0  # between: opposite-colour cells passed
                while 0 <= r < 8 and 0 <= c < 8 and board[r][c] == other:
                    r, c, between = r + dr, c + dc, between + 1
                if between and 0 <= r < 8 and 0 <= c < 8 and board[r][c] == color:
                    return True  # a good line: our colour, the other colour, ..., our colour
        return False

class Solution:
    def numRookCaptures(self, board: List[List[str]]) -> int:
        n = len(board)
        rook_r, rook_c = next((r, c) for r in range(n) for c in range(n) if board[r][c] == "R")
        captures = 0
        for dr, dc in ((1, 0), (-1, 0), (0, 1), (0, -1)):
            r, c = rook_r + dr, rook_c + dc
            while 0 <= r < n and 0 <= c < n and board[r][c] == ".":
                r += dr  # slide over empty squares
                c += dc
            if 0 <= r < n and 0 <= c < n and board[r][c] == "p":
                captures += 1  # the first piece met is a pawn (a bishop would block)
        return captures

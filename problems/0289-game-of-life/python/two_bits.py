class Solution:
    def gameOfLife(self, board: List[List[int]]) -> None:
        m, n = len(board), len(board[0])
        for r in range(m):
            for c in range(n):
                live = 0  # live neighbours, read from bit 0: the state BEFORE this step
                for nr in range(max(0, r - 1), min(m, r + 2)):
                    for nc in range(max(0, c - 1), min(n, c + 2)):
                        if (nr, nc) != (r, c):
                            live += board[nr][nc] & 1
                if live == 3 or (board[r][c] & 1 and live == 2):
                    board[r][c] |= 2  # bit 1: the cell lives in the next generation
        for r in range(m):
            for c in range(n):
                board[r][c] >>= 1  # drop the old state, keep the new one

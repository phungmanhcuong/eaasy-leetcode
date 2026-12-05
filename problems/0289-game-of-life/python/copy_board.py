class Solution:
    def gameOfLife(self, board: List[List[int]]) -> None:
        m, n = len(board), len(board[0])
        old = [row[:] for row in board]  # the generation before this step
        for r in range(m):
            for c in range(n):
                live = sum(
                    old[nr][nc]
                    for nr in range(max(0, r - 1), min(m, r + 2))
                    for nc in range(max(0, c - 1), min(n, c + 2))
                    if (nr, nc) != (r, c)
                )
                board[r][c] = 1 if live == 3 or (old[r][c] == 1 and live == 2) else 0

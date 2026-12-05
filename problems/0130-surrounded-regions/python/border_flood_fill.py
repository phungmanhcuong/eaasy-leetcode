class Solution:
    def solve(self, board: List[List[str]]) -> None:
        m, n = len(board), len(board[0])
        # 1. every 'O' on the border is safe: mark it and start a search from it
        stack = []
        for r in range(m):
            for c in range(n):
                if (r in (0, m - 1) or c in (0, n - 1)) and board[r][c] == "O":
                    board[r][c] = "S"
                    stack.append((r, c))
        # 2. everything connected to a safe cell is safe
        while stack:
            r, c = stack.pop()
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < m and 0 <= nc < n and board[nr][nc] == "O":
                    board[nr][nc] = "S"
                    stack.append((nr, nc))
        # 3. what is still 'O' is surrounded; safe cells get their 'O' back
        for r in range(m):
            for c in range(n):
                board[r][c] = "O" if board[r][c] == "S" else "X"

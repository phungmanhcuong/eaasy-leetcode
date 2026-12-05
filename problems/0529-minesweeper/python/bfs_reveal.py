class Solution:
    def updateBoard(self, board: List[List[str]], click: List[int]) -> List[List[str]]:
        m, n = len(board), len(board[0])
        r0, c0 = click
        if board[r0][c0] == "M":
            board[r0][c0] = "X"
            return board
        queue = deque([(r0, c0)])
        board[r0][c0] = "B"  # mark when queued, so that no cell is queued twice
        while queue:
            r, c = queue.popleft()
            around = [
                (nr, nc)
                for nr in range(max(0, r - 1), min(m, r + 2))
                for nc in range(max(0, c - 1), min(n, c + 2))
                if (nr, nc) != (r, c)
            ]
            mines = sum(board[nr][nc] == "M" for nr, nc in around)
            if mines:
                board[r][c] = str(mines)
                continue  # a number: do not spread from here
            for nr, nc in around:
                if board[nr][nc] == "E":
                    board[nr][nc] = "B"
                    queue.append((nr, nc))
        return board

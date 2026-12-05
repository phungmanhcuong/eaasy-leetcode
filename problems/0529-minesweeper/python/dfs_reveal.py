class Solution:
    def updateBoard(self, board: List[List[str]], click: List[int]) -> List[List[str]]:
        m, n = len(board), len(board[0])

        def neighbours(r: int, c: int):
            for nr in range(max(0, r - 1), min(m, r + 2)):
                for nc in range(max(0, c - 1), min(n, c + 2)):
                    if (nr, nc) != (r, c):
                        yield nr, nc

        def reveal(r: int, c: int) -> None:
            if board[r][c] != "E":
                return  # already revealed, or a mine
            mines = sum(board[nr][nc] == "M" for nr, nc in neighbours(r, c))
            if mines:
                board[r][c] = str(mines)  # a number: the spread stops here
                return
            board[r][c] = "B"  # a blank: open all eight neighbours too
            for nr, nc in neighbours(r, c):
                reveal(nr, nc)

        r, c = click
        if board[r][c] == "M":
            board[r][c] = "X"  # game over
        else:
            reveal(r, c)
        return board

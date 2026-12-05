class Solution:
    _reachable = None  # every position of every possible game, computed once

    def validTicTacToe(self, board: List[str]) -> bool:
        if Solution._reachable is None:
            lines = [(0, 1, 2), (3, 4, 5), (6, 7, 8), (0, 3, 6), (1, 4, 7), (2, 5, 8), (0, 4, 8), (2, 4, 6)]
            reachable = set()

            def play(cells: str, turn: str) -> None:
                if cells in reachable:
                    return
                reachable.add(cells)
                if any(cells[a] != " " and cells[a] == cells[b] == cells[c] for a, b, c in lines):
                    return  # the game is over: no further moves
                for i in range(9):
                    if cells[i] == " ":
                        play(cells[:i] + turn + cells[i + 1:], "O" if turn == "X" else "X")

            play(" " * 9, "X")
            Solution._reachable = reachable
        return "".join(board) in Solution._reachable

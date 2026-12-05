class Solution:
    def validTicTacToe(self, board: List[str]) -> bool:
        cells = "".join(board)
        xs, os = cells.count("X"), cells.count("O")
        if not os <= xs <= os + 1:
            return False  # X moves first and the players alternate

        lines = [(0, 1, 2), (3, 4, 5), (6, 7, 8), (0, 3, 6), (1, 4, 7), (2, 5, 8), (0, 4, 8), (2, 4, 6)]

        def wins(p: str) -> bool:
            return any(all(cells[i] == p for i in line) for line in lines)

        if wins("X") and xs != os + 1:
            return False  # the game ended with X's move
        if wins("O") and xs != os:
            return False  # the game ended with O's move
        return True  # both winning at once is excluded by the two conditions above

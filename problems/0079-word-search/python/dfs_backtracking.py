class Solution:
    def exist(self, board: List[List[str]], word: str) -> bool:
        m, n = len(board), len(board[0])

        def search(k: int, r: int, c: int) -> bool:
            """Can word[k:] be spelled starting at cell (r, c)?"""
            if not (0 <= r < m and 0 <= c < n) or board[r][c] != word[k]:
                return False  # off the board, wrong letter, or a cell already on the path ('#')
            if k == len(word) - 1:
                return True
            saved = board[r][c]
            board[r][c] = "#"  # mark the cell as used on the current path
            found = (
                search(k + 1, r + 1, c)
                or search(k + 1, r - 1, c)
                or search(k + 1, r, c + 1)
                or search(k + 1, r, c - 1)
            )
            board[r][c] = saved  # undo: another path may use this cell
            return found

        return any(search(0, r, c) for r in range(m) for c in range(n))

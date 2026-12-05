class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        seen = set()
        for r in range(9):
            for c in range(9):
                d = board[r][c]
                if d == ".":
                    continue
                entries = [("row", r, d), ("column", c, d), ("box", r // 3, c // 3, d)]
                if any(e in seen for e in entries):
                    return False
                seen.update(entries)
        return True

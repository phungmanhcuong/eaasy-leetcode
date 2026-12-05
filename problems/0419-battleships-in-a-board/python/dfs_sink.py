class Solution:
    def countBattleships(self, board: List[List[str]]) -> int:
        m, n = len(board), len(board[0])
        count = 0
        for r in range(m):
            for c in range(n):
                if board[r][c] == "X":
                    count += 1
                    # sink the whole ship; in scanning order its other cells are below or to the right
                    rr, cc = r, c
                    while rr < m and board[rr][c] == "X":
                        board[rr][c] = "."
                        rr += 1
                    cc += 1
                    while cc < n and board[r][cc] == "X":
                        board[r][cc] = "."
                        cc += 1
        return count

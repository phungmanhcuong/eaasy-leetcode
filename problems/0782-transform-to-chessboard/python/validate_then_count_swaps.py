class Solution:
    def movesToChessboard(self, board: List[List[int]]) -> int:
        n = len(board)
        # 1. every 2 x 2 "rectangle" with a corner at (0, 0) must hold an even number of ones:
        #    each row is then equal to the first row or to its complement
        if any(board[0][0] ^ board[r][0] ^ board[0][c] ^ board[r][c] for r in range(n) for c in range(n)):
            return -1
        row_ones = sum(board[0])  # ones in the first row
        col_ones = sum(board[r][0] for r in range(n))  # ones in the first column
        # 2. the first row and the first column must be balanced
        if not n // 2 <= row_ones <= (n + 1) // 2 or not n // 2 <= col_ones <= (n + 1) // 2:
            return -1
        row_misplaced = sum(board[r][0] == r % 2 for r in range(n))
        col_misplaced = sum(board[0][c] == c % 2 for c in range(n))
        # 3. a swap repairs two misplaced lines, so the count used must be even
        if n % 2:
            if col_misplaced % 2:
                col_misplaced = n - col_misplaced  # only the other target pattern is reachable
            if row_misplaced % 2:
                row_misplaced = n - row_misplaced
        else:
            col_misplaced = min(col_misplaced, n - col_misplaced)  # either target pattern: take the cheaper
            row_misplaced = min(row_misplaced, n - row_misplaced)
        return (col_misplaced + row_misplaced) // 2

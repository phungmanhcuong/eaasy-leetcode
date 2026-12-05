class Solution:
    def exist(self, board: List[List[str]], word: str) -> bool:
        m, n = len(board), len(board[0])
        if len(word) > m * n:
            return False
        # 1. the board must hold every letter often enough
        have = Counter(ch for row in board for ch in row)
        if any(have[ch] < cnt for ch, cnt in Counter(word).items()):
            return False
        # 2. start from the end whose letter is rarer on the board: fewer starting cells
        if have[word[0]] > have[word[-1]]:
            word = word[::-1]

        def search(k: int, r: int, c: int) -> bool:
            if not (0 <= r < m and 0 <= c < n) or board[r][c] != word[k]:
                return False
            if k == len(word) - 1:
                return True
            saved = board[r][c]
            board[r][c] = "#"
            found = (
                search(k + 1, r + 1, c)
                or search(k + 1, r - 1, c)
                or search(k + 1, r, c + 1)
                or search(k + 1, r, c - 1)
            )
            board[r][c] = saved
            return found

        return any(search(0, r, c) for r in range(m) for c in range(n))

class Solution:
    def pathsWithMaxScore(self, board: List[str]) -> List[int]:
        mod = 1_000_000_007
        n = len(board)
        score = [[-1] * n for _ in range(n)]  # best score from S to (r, c); -1 = unreachable
        ways = [[0] * n for _ in range(n)]  # number of paths with that best score
        score[n - 1][n - 1], ways[n - 1][n - 1] = 0, 1
        for r in range(n - 1, -1, -1):
            for c in range(n - 1, -1, -1):
                cell = board[r][c]
                if cell == "X" or (r, c) == (n - 1, n - 1):
                    continue
                for fr, fc in ((r + 1, c), (r, c + 1), (r + 1, c + 1)):  # we move up / left / up-left towards E
                    if fr < n and fc < n and score[fr][fc] >= 0:
                        s = score[fr][fc]
                        if s > score[r][c]:
                            score[r][c], ways[r][c] = s, ways[fr][fc]
                        elif s == score[r][c]:
                            ways[r][c] = (ways[r][c] + ways[fr][fc]) % mod  # another way to the same best
                if score[r][c] >= 0 and cell != "E":
                    score[r][c] += int(cell)
        return [score[0][0], ways[0][0]] if score[0][0] >= 0 else [0, 0]

class Solution:
    def knightProbability(self, n: int, k: int, row: int, column: int) -> float:
        moves = ((1, 2), (2, 1), (-1, 2), (-2, 1), (1, -2), (2, -1), (-1, -2), (-2, -1))
        prob = [[0.0] * n for _ in range(n)]  # probability of being on each cell after the moves so far
        prob[row][column] = 1.0
        for _ in range(k):
            nxt = [[0.0] * n for _ in range(n)]
            for r in range(n):
                for c in range(n):
                    p = prob[r][c]
                    if p == 0:
                        continue
                    for dr, dc in moves:
                        nr, nc = r + dr, c + dc
                        if 0 <= nr < n and 0 <= nc < n:
                            nxt[nr][nc] += p / 8  # mass that leaves the board is simply dropped
            prob = nxt
        return sum(map(sum, prob))

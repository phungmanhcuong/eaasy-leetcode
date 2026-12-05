class Solution:
    def knightProbability(self, n: int, k: int, row: int, column: int) -> float:
        moves = ((1, 2), (2, 1), (-1, 2), (-2, 1), (1, -2), (2, -1), (-1, -2), (-2, -1))

        @cache
        def survive(left: int, r: int, c: int) -> float:
            """Probability of still being on the board after `left` more moves from (r, c)."""
            if not (0 <= r < n and 0 <= c < n):
                return 0.0  # already off the board
            if left == 0:
                return 1.0
            return sum(survive(left - 1, r + dr, c + dc) for dr, dc in moves) / 8

        return survive(k, row, column)

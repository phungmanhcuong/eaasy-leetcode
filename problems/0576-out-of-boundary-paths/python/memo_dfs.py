class Solution:
    def findPaths(self, m: int, n: int, maxMove: int, startRow: int, startColumn: int) -> int:
        mod = 1_000_000_007

        @cache
        def count(r: int, c: int, left: int) -> int:
            """Number of ways to leave the grid from (r, c) with at most `left` moves."""
            if not (0 <= r < m and 0 <= c < n):
                return 1  # already outside: one finished path
            if left == 0:
                return 0
            return (count(r + 1, c, left - 1) + count(r - 1, c, left - 1)
                    + count(r, c + 1, left - 1) + count(r, c - 1, left - 1)) % mod

        return count(startRow, startColumn, maxMove)

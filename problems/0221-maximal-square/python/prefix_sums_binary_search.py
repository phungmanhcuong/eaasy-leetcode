class Solution:
    def maximalSquare(self, matrix: List[List[str]]) -> int:
        m, n = len(matrix), len(matrix[0])
        total = [[0] * (n + 1) for _ in range(m + 1)]  # total[r][c]: ones in the top-left r x c block
        for r in range(m):
            for c in range(n):
                total[r + 1][c + 1] = total[r][c + 1] + total[r + 1][c] - total[r][c] + (matrix[r][c] == "1")

        def exists(side: int) -> bool:
            return any(
                total[r][c] - total[r - side][c] - total[r][c - side] + total[r - side][c - side] == side * side
                for r in range(side, m + 1)
                for c in range(side, n + 1)
            )

        lo, hi = 0, min(m, n)  # largest side for which an all-ones square exists
        while lo < hi:
            mid = (lo + hi + 1) // 2
            if exists(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo * lo

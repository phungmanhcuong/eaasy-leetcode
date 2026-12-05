class Solution:
    def findDiagonalOrder(self, mat: List[List[int]]) -> List[int]:
        m, n = len(mat), len(mat[0])
        res = []
        for d in range(m + n - 1):  # the diagonal with r + c == d
            r_low = max(0, d - (n - 1))  # smallest row on this diagonal
            r_high = min(m - 1, d)  # largest row on this diagonal
            rows = range(r_high, r_low - 1, -1) if d % 2 == 0 else range(r_low, r_high + 1)
            res.extend(mat[r][d - r] for r in rows)  # even diagonals run upwards, odd ones downwards
        return res

class Solution:
    def maxArea(self, mat: List[List[int]]) -> int:
        m, n = len(mat), len(mat[0])
        best = [[0] * n for _ in range(m)]  # largest all-ones square with bottom-right corner here
        for r in range(m):
            for c in range(n):
                if mat[r][c]:
                    best[r][c] = 1 + (min(best[r - 1][c - 1], best[r - 1][c], best[r][c - 1]) if r and c else 0)

        def two_fit(k: int) -> bool:
            """Can two side-k squares sit apart? Their corners must differ by at least k rows or k columns."""
            rows = [r for r in range(m) for c in range(n) if best[r][c] >= k]
            if not rows:
                return False
            cols = [c for r in range(m) for c in range(n) if best[r][c] >= k]
            return max(rows) - min(rows) >= k or max(cols) - min(cols) >= k

        lo, hi = 0, min(m, n)
        while lo < hi:
            mid = (lo + hi + 1) // 2
            if two_fit(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo * lo

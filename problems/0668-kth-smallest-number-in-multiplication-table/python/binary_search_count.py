class Solution:
    def findKthNumber(self, m: int, n: int, k: int) -> int:
        def count_at_most(x: int) -> int:
            """Number of table entries i * j <= x (row i holds i, 2i, ..., ni)."""
            return sum(min(x // i, n) for i in range(1, m + 1))

        lo, hi = 1, m * n
        while lo < hi:
            mid = (lo + hi) // 2
            if count_at_most(mid) >= k:
                hi = mid  # at least k entries are <= mid: the answer is mid or smaller
            else:
                lo = mid + 1
        return lo

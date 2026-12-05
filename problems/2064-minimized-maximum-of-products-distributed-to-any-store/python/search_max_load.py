class Solution:
    def minimizedMaximum(self, n: int, quantities: List[int]) -> int:
        lo, hi = 1, max(quantities)
        while lo < hi:  # the smallest load that fits into n stores
            mid = (lo + hi) // 2
            if sum((q + mid - 1) // mid for q in quantities) <= n:  # stores needed per product
                hi = mid
            else:
                lo = mid + 1
        return lo

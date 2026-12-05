class Solution:
    def mySqrt(self, x: int) -> int:
        lo, hi = 0, x  # the answer is the last r in [0, x] with r * r <= x
        while lo < hi:
            mid = (lo + hi + 1) // 2  # upper middle, so that lo = mid always makes progress
            if mid * mid <= x:
                lo = mid  # mid is a candidate: keep it
            else:
                hi = mid - 1
        return lo

class Solution:
    def arrangeCoins(self, n: int) -> int:
        lo, hi = 0, n  # largest k with k (k + 1) / 2 <= n
        while lo < hi:
            mid = (lo + hi + 1) // 2  # upper middle: the loop moves lo up to mid
            if mid * (mid + 1) // 2 <= n:
                lo = mid
            else:
                hi = mid - 1
        return lo

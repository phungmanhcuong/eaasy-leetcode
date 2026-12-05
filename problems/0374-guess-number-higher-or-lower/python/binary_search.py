class Solution:
    def guessNumber(self, n: int) -> int:
        lo, hi = 1, n
        while lo < hi:
            mid = (lo + hi) // 2
            if guess(mid) <= 0:
                hi = mid  # the pick is mid or lower
            else:
                lo = mid + 1  # the pick is higher
        return lo

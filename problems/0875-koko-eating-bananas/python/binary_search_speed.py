class Solution:
    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        def hours(speed: int) -> int:
            return sum((p + speed - 1) // speed for p in piles)  # ceiling of p / speed

        lo, hi = 1, max(piles)  # at the largest pile's size every pile takes one hour
        while lo < hi:
            mid = (lo + hi) // 2
            if hours(mid) <= h:
                hi = mid  # fast enough: try slower
            else:
                lo = mid + 1
        return lo

class Solution:
    def minNumberOfSeconds(self, mountainHeight: int, workerTimes: List[int]) -> int:
        def units(T: int) -> int:
            """Total units all workers can remove in time T."""
            total = 0
            for t in workerTimes:
                limit = T // t  # need x(x + 1)/2 <= limit
                total += (isqrt(8 * limit + 1) - 1) // 2
            return total

        lo, hi = 1, max(workerTimes) * mountainHeight * (mountainHeight + 1) // 2  # the slowest alone finishes by then
        while lo < hi:
            mid = (lo + hi) // 2
            if units(mid) >= mountainHeight:
                hi = mid
            else:
                lo = mid + 1
        return lo

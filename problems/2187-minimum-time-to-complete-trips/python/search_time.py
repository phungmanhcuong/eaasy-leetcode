class Solution:
    def minimumTime(self, time: List[int], totalTrips: int) -> int:
        lo, hi = 1, min(time) * totalTrips  # the fastest bus alone is enough by then
        while lo < hi:
            mid = (lo + hi) // 2
            if sum(mid // t for t in time) >= totalTrips:
                hi = mid
            else:
                lo = mid + 1
        return lo

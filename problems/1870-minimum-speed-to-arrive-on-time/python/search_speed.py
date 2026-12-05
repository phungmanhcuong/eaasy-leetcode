class Solution:
    def minSpeedOnTime(self, dist: List[int], hour: float) -> int:
        def on_time(speed: int) -> bool:
            time = sum(-(-d // speed) for d in dist[:-1])  # wait for the next whole hour
            return time + dist[-1] / speed <= hour + 1e-9  # the last train needs no waiting

        lo, hi = 1, 10_000_000  # the answer never needs to be higher than this
        if not on_time(hi):
            return -1
        while lo < hi:  # the smallest speed that is on time
            mid = (lo + hi) // 2
            if on_time(mid):
                hi = mid
            else:
                lo = mid + 1
        return lo

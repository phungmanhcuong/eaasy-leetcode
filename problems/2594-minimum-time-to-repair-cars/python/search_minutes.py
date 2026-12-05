class Solution:
    def repairCars(self, ranks: List[int], cars: int) -> int:
        lo, hi = 1, min(ranks) * cars * cars  # the best mechanic alone can do it by then
        while lo < hi:
            mid = (lo + hi) // 2
            if sum(isqrt(mid // r) for r in ranks) >= cars:  # n cars take r * n^2 minutes
                hi = mid
            else:
                lo = mid + 1
        return lo

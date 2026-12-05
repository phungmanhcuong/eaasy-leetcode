class Solution:
    def minimumTime(self, d: List[int], r: List[int]) -> int:
        both = lcm(r[0], r[1])  # both recharge at multiples of this

        def ok(t: int) -> bool:
            return (t - t // r[0] >= d[0] and t - t // r[1] >= d[1]  # each drone has enough free hours
                    and t - t // both >= d[0] + d[1])  # and together they have enough

        lo, hi = 1, 4 * 10**15
        while lo < hi:
            mid = (lo + hi) // 2
            if ok(mid):
                hi = mid
            else:
                lo = mid + 1
        return lo

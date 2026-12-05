class Solution:
    def maxPossibleScore(self, start: List[int], d: int) -> int:
        s = sorted(start)

        def fits(gap: int) -> bool:
            """Can every chosen number be at least gap after the previous one?"""
            last = -inf
            for x in s:
                pick = max(x, last + gap)  # as early as allowed
                if pick > x + d:
                    return False  # does not fit in [x, x + d]
                last = pick
            return True

        lo, hi = 0, s[-1] + d - s[0]  # no gap can be bigger than the whole span
        while lo < hi:
            mid = (lo + hi + 1) // 2
            if fits(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo

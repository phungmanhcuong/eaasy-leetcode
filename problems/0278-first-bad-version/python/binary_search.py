class Solution:
    def firstBadVersion(self, n: int) -> int:
        lo, hi = 1, n  # the first bad version lies in [lo, hi]
        while lo < hi:
            mid = (lo + hi) // 2
            if isBadVersion(mid):
                hi = mid  # mid is bad: the first bad one is mid or earlier
            else:
                lo = mid + 1  # mid is good: the first bad one is later
        return lo

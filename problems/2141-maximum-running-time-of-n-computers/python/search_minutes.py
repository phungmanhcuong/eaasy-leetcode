class Solution:
    def maxRunTime(self, n: int, batteries: List[int]) -> int:
        lo, hi = 0, sum(batteries) // n
        while lo < hi:  # the longest time that works
            mid = (lo + hi + 1) // 2
            usable = sum(min(b, mid) for b in batteries)  # one computer at a time: at most mid minutes each
            if usable >= n * mid:
                lo = mid
            else:
                hi = mid - 1
        return lo

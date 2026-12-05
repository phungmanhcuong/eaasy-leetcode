class Solution:
    def minimizeMax(self, nums: List[int], p: int) -> int:
        a = sorted(nums)

        def pairs_with(d: int) -> int:
            count, i = 0, 0
            while i + 1 < len(a):
                if a[i + 1] - a[i] <= d:
                    count += 1
                    i += 2  # both are used: skip the partner
                else:
                    i += 1
            return count

        lo, hi = 0, a[-1] - a[0]
        while lo < hi:  # the smallest d that allows p pairs
            mid = (lo + hi) // 2
            if pairs_with(mid) >= p:
                hi = mid
            else:
                lo = mid + 1
        return lo

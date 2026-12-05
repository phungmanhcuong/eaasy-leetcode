class Solution:
    def minSumSquareDiff(self, nums1: List[int], nums2: List[int], k1: int, k2: int) -> int:
        d = [abs(a - b) for a, b in zip(nums1, nums2)]  # only the gap between the two numbers matters
        k = k1 + k2  # both budgets just shrink a gap by 1
        if sum(d) <= k:
            return 0
        lo, hi = 0, max(d)
        while lo < hi:  # the lowest level we can cut every gap down to
            mid = (lo + hi) // 2
            if sum(max(0, x - mid) for x in d) <= k:
                hi = mid
            else:
                lo = mid + 1
        left = k - sum(max(0, x - lo) for x in d)
        d = [min(x, lo) for x in d]
        at_level = d.count(lo)
        cut = min(left, at_level) if lo > 0 else 0  # spend the rest on gaps sitting at the level
        return (at_level - cut) * lo * lo + cut * (lo - 1) ** 2 + sum(x * x for x in d if x < lo)

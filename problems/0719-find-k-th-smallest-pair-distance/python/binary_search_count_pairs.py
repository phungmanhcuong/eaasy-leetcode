class Solution:
    def smallestDistancePair(self, nums: List[int], k: int) -> int:
        a = sorted(nums)

        def pairs_within(d: int) -> int:
            """Number of pairs (i < j) with a[j] - a[i] <= d."""
            count = left = 0
            for right, x in enumerate(a):
                while x - a[left] > d:
                    left += 1
                count += right - left  # partners of a[right] among the elements to its left
            return count

        lo, hi = 0, a[-1] - a[0]
        while lo < hi:
            mid = (lo + hi) // 2
            if pairs_within(mid) >= k:
                hi = mid  # at least k pairs have distance <= mid: the answer is mid or smaller
            else:
                lo = mid + 1
        return lo

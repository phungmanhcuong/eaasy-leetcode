class Solution:
    def splitArray(self, nums: List[int], k: int) -> int:
        def parts_needed(limit: int) -> int:
            """Fewest parts when no part may sum to more than limit (limit >= every element)."""
            parts, total = 1, 0
            for x in nums:
                if total + x > limit:
                    parts += 1  # x does not fit: it starts a new part
                    total = 0
                total += x
            return parts

        lo, hi = max(nums), sum(nums)  # the largest element; everything in one part
        while lo < hi:  # smallest limit for which at most k parts suffice
            mid = (lo + hi) // 2
            if parts_needed(mid) <= k:
                hi = mid
            else:
                lo = mid + 1
        return lo

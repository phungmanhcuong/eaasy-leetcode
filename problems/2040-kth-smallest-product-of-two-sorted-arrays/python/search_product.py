class Solution:
    def kthSmallestProduct(self, nums1: List[int], nums2: List[int], k: int) -> int:
        m = len(nums2)

        def count_at_most(x: int) -> int:
            """How many pairs have a * b <= x."""
            count = 0
            for a in nums1:
                if a == 0:
                    count += m if x >= 0 else 0
                elif a > 0:
                    count += bisect_right(nums2, x // a)  # b <= x / a, rounded down
                else:
                    count += m - bisect_left(nums2, -(x // -a))  # b >= x / a, rounded up
            return count

        lo, hi = -10**10, 10**10
        while lo < hi:  # the smallest value with at least k products <= it
            mid = (lo + hi) // 2
            if count_at_most(mid) >= k:
                hi = mid
            else:
                lo = mid + 1
        return lo

class Solution:
    def findMedianSortedArrays(self, nums1: List[int], nums2: List[int]) -> float:
        if len(nums1) > len(nums2):
            nums1, nums2 = nums2, nums1  # search on the shorter array
        m, n = len(nums1), len(nums2)
        half = (m + n + 1) // 2  # size of the left part; it gets the middle value when the total is odd
        lo, hi = 0, m
        while lo <= hi:
            i = (lo + hi) // 2  # values taken from nums1 into the left part
            j = half - i  # values taken from nums2 into the left part
            left1 = nums1[i - 1] if i > 0 else -inf
            right1 = nums1[i] if i < m else inf
            left2 = nums2[j - 1] if j > 0 else -inf
            right2 = nums2[j] if j < n else inf
            if left1 > right2:
                hi = i - 1  # took too many from nums1
            elif left2 > right1:
                lo = i + 1  # took too few from nums1
            else:
                if (m + n) % 2:
                    return float(max(left1, left2))
                return (max(left1, left2) + min(right1, right2)) / 2
        raise ValueError("inputs are not sorted")

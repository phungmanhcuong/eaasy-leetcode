class Solution:
    def maxDistance(self, nums1: List[int], nums2: List[int]) -> int:
        i = j = best = 0
        while i < len(nums1) and j < len(nums2):
            if nums1[i] <= nums2[j]:
                best = max(best, j - i)  # a valid pair (j < i gives a negative distance, never chosen)
                j += 1  # try to go further
            else:
                i += 1  # nums1[i] too big: a smaller one comes next
        return best

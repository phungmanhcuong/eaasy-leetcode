class Solution:
    def maxNonDecreasingLength(self, nums1: List[int], nums2: List[int]) -> int:
        a = b = best = 1  # longest run ending at i that takes nums1[i] / nums2[i]
        for i in range(1, len(nums1)):
            prev = ((nums1[i - 1], a), (nums2[i - 1], b))
            a = max([1] + [run + 1 for v, run in prev if v <= nums1[i]])
            b = max([1] + [run + 1 for v, run in prev if v <= nums2[i]])
            best = max(best, a, b)
        return best

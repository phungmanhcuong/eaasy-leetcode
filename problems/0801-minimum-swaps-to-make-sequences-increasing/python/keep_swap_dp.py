class Solution:
    def minSwap(self, nums1: List[int], nums2: List[int]) -> int:
        keep, swap = 0, 1  # fewest swaps for the prefix with position i not swapped / swapped
        for i in range(1, len(nums1)):
            next_keep = next_swap = inf
            # the two positions are in order as they stand: do the same thing at both
            if nums1[i - 1] < nums1[i] and nums2[i - 1] < nums2[i]:
                next_keep, next_swap = keep, swap + 1
            # they are in order crosswise: do different things
            if nums1[i - 1] < nums2[i] and nums2[i - 1] < nums1[i]:
                next_keep, next_swap = min(next_keep, swap), min(next_swap, keep + 1)
            keep, swap = next_keep, next_swap
        return min(keep, swap)

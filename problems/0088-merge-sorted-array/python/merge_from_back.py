class Solution:
    def merge(self, nums1: List[int], m: int, nums2: List[int], n: int) -> None:
        i, j = m - 1, n - 1  # last unplaced value of each array
        write = m + n - 1  # next free cell, filled from the back
        while j >= 0:  # once nums2 is used up, the rest of nums1 is already in place
            if i >= 0 and nums1[i] > nums2[j]:
                nums1[write] = nums1[i]
                i -= 1
            else:
                nums1[write] = nums2[j]
                j -= 1
            write -= 1

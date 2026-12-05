class Solution:
    def maximumSetSize(self, nums1: List[int], nums2: List[int]) -> int:
        s1, s2 = set(nums1), set(nums2)
        shared = len(s1 & s2)
        half = len(nums1) // 2
        only1 = min(len(s1) - shared, half)  # values only nums1 has
        only2 = min(len(s2) - shared, half)  # values only nums2 has
        return min(only1 + only2 + shared, 2 * half)  # shared values fill the free spots

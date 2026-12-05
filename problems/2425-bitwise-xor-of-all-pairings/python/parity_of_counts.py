class Solution:
    def xorAllNums(self, nums1: List[int], nums2: List[int]) -> int:
        res = 0
        if len(nums2) % 2:  # each nums1 value is used an odd number of times
            for x in nums1:
                res ^= x
        if len(nums1) % 2:
            for x in nums2:
                res ^= x
        return res

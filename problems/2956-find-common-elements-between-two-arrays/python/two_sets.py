class Solution:
    def findIntersectionValues(self, nums1: List[int], nums2: List[int]) -> List[int]:
        in1, in2 = set(nums1), set(nums2)
        return [sum(x in in2 for x in nums1), sum(x in in1 for x in nums2)]

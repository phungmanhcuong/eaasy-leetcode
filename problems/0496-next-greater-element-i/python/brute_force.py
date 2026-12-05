class Solution:
    def nextGreaterElement(self, nums1: List[int], nums2: List[int]) -> List[int]:
        res = []
        for x in nums1:
            start = nums2.index(x)
            res.append(next((y for y in nums2[start + 1:] if y > x), -1))
        return res

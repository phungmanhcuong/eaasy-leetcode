class Solution:
    def minOperations(self, nums1: List[int], nums2: List[int]) -> int:
        last = nums2[-1]  # the extra number at the end
        total = 1 + sum(abs(a - b) for a, b in zip(nums1, nums2))  # every move, plus the copy
        extra = min(max(0, min(a, b) - last, last - max(a, b)) for a, b in zip(nums1, nums2))  # copy it on the way
        return total + extra

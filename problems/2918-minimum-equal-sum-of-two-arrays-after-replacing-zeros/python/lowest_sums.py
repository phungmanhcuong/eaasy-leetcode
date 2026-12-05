class Solution:
    def minSum(self, nums1: List[int], nums2: List[int]) -> int:
        sum1 = sum(max(x, 1) for x in nums1)  # a 0 becomes at least 1
        sum2 = sum(max(x, 1) for x in nums2)
        zeros1, zeros2 = nums1.count(0), nums2.count(0)
        if (sum1 < sum2 and zeros1 == 0) or (sum2 < sum1 and zeros2 == 0):
            return -1  # the smaller side has no zero to grow
        return max(sum1, sum2)

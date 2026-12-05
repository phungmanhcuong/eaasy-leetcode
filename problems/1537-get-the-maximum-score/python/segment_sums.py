class Solution:
    def maxSum(self, nums1: List[int], nums2: List[int]) -> int:
        i = j = 0
        a = b = total = 0  # a, b: sums of each array since the last shared value
        while i < len(nums1) or j < len(nums2):
            if j == len(nums2) or (i < len(nums1) and nums1[i] < nums2[j]):
                a += nums1[i]
                i += 1
            elif i == len(nums1) or nums2[j] < nums1[i]:
                b += nums2[j]
                j += 1
            else:  # a value in both arrays: we may switch here
                total += max(a, b) + nums1[i]
                a = b = 0
                i += 1
                j += 1
        total += max(a, b)  # the last stretch
        return total % 1_000_000_007

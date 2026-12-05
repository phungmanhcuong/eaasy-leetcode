class Solution:
    def maxUncrossedLines(self, nums1: List[int], nums2: List[int]) -> int:
        n = len(nums2)
        prev = [0] * (n + 1)  # best for the processed prefix of nums1 and each prefix of nums2
        for x in nums1:
            cur = [0] * (n + 1)
            for j in range(1, n + 1):
                if x == nums2[j - 1]:
                    cur[j] = prev[j - 1] + 1  # draw a line between these two
                else:
                    cur[j] = max(prev[j], cur[j - 1])  # leave one of them unmatched
            prev = cur
        return prev[n]

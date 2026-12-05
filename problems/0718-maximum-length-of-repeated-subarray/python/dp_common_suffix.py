class Solution:
    def findLength(self, nums1: List[int], nums2: List[int]) -> int:
        n = len(nums2)
        dp = [0] * (n + 1)  # dp[j]: longest common suffix of nums1[:i] and nums2[:j]
        best = 0
        for x in nums1:
            for j in range(n, 0, -1):  # right to left: dp[j - 1] still belongs to the previous row
                dp[j] = dp[j - 1] + 1 if x == nums2[j - 1] else 0
                if dp[j] > best:
                    best = dp[j]
        return best

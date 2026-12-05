class Solution:
    def maxScore(self, nums1: List[int], nums2: List[int], k: int) -> int:
        n, m = len(nums1), len(nums2)
        none = -inf  # "cannot be done"
        prev = [[0] * (m + 1) for _ in range(n + 1)]  # t - 1 pairs
        for _ in range(k):
            cur = [[none] * (m + 1) for _ in range(n + 1)]
            for i in range(1, n + 1):
                a, row, up, diag = nums1[i - 1], cur[i], cur[i - 1], prev[i - 1]
                for j in range(1, m + 1):
                    row[j] = max(up[j], row[j - 1], diag[j - 1] + a * nums2[j - 1])  # skip one, or pair them
            prev = cur
        return prev[n][m]

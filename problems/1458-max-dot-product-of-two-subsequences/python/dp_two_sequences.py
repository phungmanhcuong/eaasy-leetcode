class Solution:
    def maxDotProduct(self, nums1: List[int], nums2: List[int]) -> int:
        m, n = len(nums1), len(nums2)
        best = [[-inf] * (n + 1) for _ in range(m + 1)]  # best non-empty product using the first i and j
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                pair = nums1[i - 1] * nums2[j - 1]
                best[i][j] = max(
                    best[i - 1][j], best[i][j - 1],  # skip one of the two last numbers
                    pair + max(0, best[i - 1][j - 1]),  # pair them, adding the earlier best if it helps
                )
        return best[m][n]

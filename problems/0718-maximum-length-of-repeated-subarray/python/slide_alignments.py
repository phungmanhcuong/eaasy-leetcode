class Solution:
    def findLength(self, nums1: List[int], nums2: List[int]) -> int:
        m, n = len(nums1), len(nums2)
        best = 0
        # offset = (index in nums1) - (index in nums2) for the positions that face each other
        for offset in range(-(n - 1), m):
            run = 0
            for j in range(max(0, -offset), min(n, m - offset)):
                run = run + 1 if nums1[j + offset] == nums2[j] else 0
                if run > best:
                    best = run
        return best

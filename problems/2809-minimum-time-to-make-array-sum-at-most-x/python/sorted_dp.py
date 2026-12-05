class Solution:
    def minimumTime(self, nums1: List[int], nums2: List[int], x: int) -> int:
        n = len(nums1)
        saved = [0] * (n + 1)  # saved[j]: the most removed by resetting j indexes at seconds 1..j
        for a, b in sorted(zip(nums1, nums2), key=lambda p: p[1]):  # slow growers are reset first
            for j in range(n, 0, -1):
                saved[j] = max(saved[j], saved[j - 1] + a + j * b)  # reset at second j: grown to a + j * b
        s1, s2 = sum(nums1), sum(nums2)
        for t in range(n + 1):
            if s1 + t * s2 - saved[t] <= x:
                return t
        return -1

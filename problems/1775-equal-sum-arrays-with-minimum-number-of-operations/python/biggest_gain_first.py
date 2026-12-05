class Solution:
    def minOperations(self, nums1: List[int], nums2: List[int]) -> int:
        s1, s2 = sum(nums1), sum(nums2)
        if s1 == s2:
            return 0
        big, small = (nums1, nums2) if s1 > s2 else (nums2, nums1)
        gap = abs(s1 - s2)
        gains = Counter([x - 1 for x in big] + [6 - x for x in small])  # how much each number can close the gap
        ops = 0
        for g in range(5, 0, -1):  # the biggest changes first
            if gap <= 0:
                break
            use = min(gains[g], -(-gap // g))
            ops += use
            gap -= use * g
        return -1 if gap > 0 else ops

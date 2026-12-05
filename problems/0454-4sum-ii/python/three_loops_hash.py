class Solution:
    def fourSumCount(self, nums1: List[int], nums2: List[int], nums3: List[int], nums4: List[int]) -> int:
        last = Counter(nums4)
        return sum(last[-(a + b + c)] for a in nums1 for b in nums2 for c in nums3)

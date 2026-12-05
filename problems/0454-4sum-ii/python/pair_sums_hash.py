class Solution:
    def fourSumCount(self, nums1: List[int], nums2: List[int], nums3: List[int], nums4: List[int]) -> int:
        count = Counter(a + b for a in nums1 for b in nums2)  # sum a + b -> number of pairs with that sum
        # every pair (a, b) with a + b == -(c + d)
        return sum(count[-(c + d)] for c in nums3 for d in nums4)

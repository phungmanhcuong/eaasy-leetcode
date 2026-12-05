class Solution:
    def minCost(self, nums1: List[int], nums2: List[int]) -> int:
        in_first, total = Counter(nums1), Counter(nums1) + Counter(nums2)
        if any(c % 2 for c in total.values()):
            return -1  # cannot split evenly
        return sum(max(0, in_first[v] - c // 2) for v, c in total.items())  # nums1 has too many

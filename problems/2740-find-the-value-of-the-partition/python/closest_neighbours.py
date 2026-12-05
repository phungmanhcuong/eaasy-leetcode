class Solution:
    def findValueOfPartition(self, nums: List[int]) -> int:
        a = sorted(nums)
        return min(b - x for x, b in zip(a, a[1:]))  # split between two sorted neighbours

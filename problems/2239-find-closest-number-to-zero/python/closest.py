class Solution:
    def findClosestNumber(self, nums: List[int]) -> int:
        return max(nums, key=lambda x: (-abs(x), x))  # closest to 0 first, then the larger

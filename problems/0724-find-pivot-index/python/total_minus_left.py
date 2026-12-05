class Solution:
    def pivotIndex(self, nums: List[int]) -> int:
        total = sum(nums)
        left = 0  # sum of the elements before i
        for i, x in enumerate(nums):
            if left == total - left - x:  # right side = everything except the left side and nums[i]
                return i
            left += x
        return -1

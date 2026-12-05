class Solution:
    def findMin(self, nums: List[int]) -> int:
        for i in range(1, len(nums)):
            if nums[i] < nums[i - 1]:
                return nums[i]  # the only place where the values drop
        return nums[0]  # no drop: the array is not rotated

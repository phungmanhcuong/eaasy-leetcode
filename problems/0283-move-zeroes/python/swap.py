class Solution:
    def moveZeroes(self, nums: List[int]) -> None:
        first_zero = 0  # everything before this index is non-zero; nums[first_zero:read] are zeros
        for read in range(len(nums)):
            if nums[read] != 0:
                nums[first_zero], nums[read] = nums[read], nums[first_zero]
                first_zero += 1

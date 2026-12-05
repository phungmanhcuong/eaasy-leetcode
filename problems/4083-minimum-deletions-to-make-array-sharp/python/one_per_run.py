class Solution:
    def minDeletions(self, nums: List[int]) -> int:
        runs = 1 + sum(1 for a, b in zip(nums, nums[1:]) if a != b)  # runs of equal numbers
        return len(nums) - runs  # keep one number per run

class Solution:
    def longestSubarray(self, nums: List[int]) -> int:
        if len(nums) <= 2:
            return len(nums)
        best = run = 2  # run: length of the Fibonacci-like run ending here
        for i in range(2, len(nums)):
            run = run + 1 if nums[i - 1] + nums[i - 2] == nums[i] else 2  # else the last two start over
            best = max(best, run)
        return best

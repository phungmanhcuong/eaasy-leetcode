class Solution:
    def maxAscendingSum(self, nums: List[int]) -> int:
        run = best = nums[0]
        for a, b in zip(nums, nums[1:]):
            run = run + b if b > a else b  # continue or start again
            best = max(best, run)
        return best

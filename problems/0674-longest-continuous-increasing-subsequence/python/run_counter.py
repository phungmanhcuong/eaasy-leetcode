class Solution:
    def findLengthOfLCIS(self, nums: List[int]) -> int:
        best = run = 1  # run: length of the increasing run that ends at the current element
        for prev, cur in zip(nums, nums[1:]):
            run = run + 1 if cur > prev else 1
            best = max(best, run)
        return best

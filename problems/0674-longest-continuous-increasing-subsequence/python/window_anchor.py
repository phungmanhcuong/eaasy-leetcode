class Solution:
    def findLengthOfLCIS(self, nums: List[int]) -> int:
        best = anchor = 0  # anchor: first index of the current run
        for i in range(len(nums)):
            if i > 0 and nums[i - 1] >= nums[i]:
                anchor = i  # the run is broken: a new one starts here
            best = max(best, i - anchor + 1)
        return best

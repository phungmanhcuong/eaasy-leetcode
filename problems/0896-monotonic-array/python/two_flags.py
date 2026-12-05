class Solution:
    def isMonotonic(self, nums: List[int]) -> bool:
        rises = falls = False
        for prev, cur in zip(nums, nums[1:]):
            if cur > prev:
                rises = True
            elif cur < prev:
                falls = True
        return not (rises and falls)  # monotone unless it goes both ways

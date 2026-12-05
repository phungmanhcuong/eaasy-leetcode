class Solution:
    def runningSum(self, nums: List[int]) -> List[int]:
        return list(accumulate(nums))  # sum of nums[0..i] for each i

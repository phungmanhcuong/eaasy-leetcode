class Solution:
    def findSubarrays(self, nums: List[int]) -> bool:
        sums = [a + b for a, b in zip(nums, nums[1:])]
        return len(set(sums)) < len(sums)  # some sum appears at two positions

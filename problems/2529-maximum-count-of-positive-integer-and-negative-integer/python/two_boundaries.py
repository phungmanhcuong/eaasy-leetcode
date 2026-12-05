class Solution:
    def maximumCount(self, nums: List[int]) -> int:
        negatives = bisect_left(nums, 0)  # everything before the first number >= 0
        positives = len(nums) - bisect_left(nums, 1)  # everything from the first number >= 1
        return max(negatives, positives)

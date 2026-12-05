class Solution:
    def minStartValue(self, nums: List[int]) -> int:
        lowest = min(0, min(accumulate(nums)))  # the lowest running total (0 before any step)
        return 1 - lowest  # start + lowest must still be at least 1

class Solution:
    def smallestRangeI(self, nums: List[int], k: int) -> int:
        # the extremes approach each other by k from each side
        return max(0, max(nums) - min(nums) - 2 * k)

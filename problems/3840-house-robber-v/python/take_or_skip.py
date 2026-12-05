class Solution:
    def rob(self, nums: List[int], colors: List[int]) -> int:
        take, skip = nums[0], 0  # best total with the current house robbed / left alone
        for i in range(1, len(nums)):
            after_take = take if colors[i] != colors[i - 1] else -inf  # same colours cannot both be robbed
            take, skip = nums[i] + max(skip, after_take), max(skip, take)
        return max(take, skip)

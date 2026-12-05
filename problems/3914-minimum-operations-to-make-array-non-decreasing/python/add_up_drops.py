class Solution:
    def minOperations(self, nums: List[int]) -> int:
        return sum(max(0, a - b) for a, b in zip(nums, nums[1:]))  # each drop must be paid for once

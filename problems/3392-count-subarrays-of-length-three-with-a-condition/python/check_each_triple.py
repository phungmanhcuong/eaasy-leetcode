class Solution:
    def countSubarrays(self, nums: List[int]) -> int:
        return sum(1 for a, b, c in zip(nums, nums[1:], nums[2:]) if 2 * (a + c) == b)  # no division

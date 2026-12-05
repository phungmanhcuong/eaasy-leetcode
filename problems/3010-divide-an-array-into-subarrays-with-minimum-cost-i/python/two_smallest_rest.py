class Solution:
    def minimumCost(self, nums: List[int]) -> int:
        a, b = sorted(nums[1:])[:2]  # the two smallest after index 0
        return nums[0] + a + b

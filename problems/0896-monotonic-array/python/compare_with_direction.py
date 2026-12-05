class Solution:
    def isMonotonic(self, nums: List[int]) -> bool:
        pairs = list(zip(nums, nums[1:]))
        if nums[0] <= nums[-1]:  # the only direction the array could have
            return all(a <= b for a, b in pairs)
        return all(a >= b for a, b in pairs)

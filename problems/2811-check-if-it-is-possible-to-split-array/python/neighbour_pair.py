class Solution:
    def canSplitArray(self, nums: List[int], m: int) -> bool:
        if len(nums) <= 2:
            return True  # single numbers are always fine
        return any(a + b >= m for a, b in zip(nums, nums[1:]))  # keep this pair together until the end

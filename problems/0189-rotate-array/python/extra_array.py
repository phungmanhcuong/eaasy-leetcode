class Solution:
    def rotate(self, nums: List[int], k: int) -> None:
        k %= len(nums)
        nums[:] = nums[len(nums) - k:] + nums[:len(nums) - k]  # slice assignment changes the caller's list

class Solution:
    def check(self, nums: List[int]) -> bool:
        n = len(nums)
        return sum(nums[i] > nums[(i + 1) % n] for i in range(n)) <= 1  # compare with the next, wrapping around

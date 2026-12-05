class Solution:
    def maxRotateFunction(self, nums: List[int]) -> int:
        n = len(nums)
        # after k right rotations, position i holds nums[i - k] (Python's negative indices wrap around)
        return max(sum(i * nums[i - k] for i in range(n)) for k in range(n))

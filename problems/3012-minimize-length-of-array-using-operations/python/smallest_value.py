class Solution:
    def minimumArrayLength(self, nums: List[int]) -> int:
        m = min(nums)
        if any(x % m for x in nums):
            return 1  # x % m is a new, smaller value that wipes out everything else
        return (nums.count(m) + 1) // 2  # copies of m can only cancel in pairs

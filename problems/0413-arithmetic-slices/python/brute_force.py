class Solution:
    def numberOfArithmeticSlices(self, nums: List[int]) -> int:
        n = len(nums)
        total = 0
        for start in range(n - 2):
            diff = nums[start + 1] - nums[start]
            end = start + 2
            while end < n and nums[end] - nums[end - 1] == diff:
                total += 1  # nums[start..end] is arithmetic
                end += 1
        return total

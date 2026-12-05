class Solution:
    def minimumSwaps(self, nums: List[int]) -> int:
        zeros = nums.count(0)
        return sum(1 for x in nums[len(nums) - zeros:] if x != 0)  # non-zero numbers in the zeros' area

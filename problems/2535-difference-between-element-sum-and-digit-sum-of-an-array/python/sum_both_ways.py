class Solution:
    def differenceOfSum(self, nums: List[int]) -> int:
        digits = sum(int(d) for x in nums for d in str(x))
        return abs(sum(nums) - digits)

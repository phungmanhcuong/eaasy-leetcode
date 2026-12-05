class Solution:
    def maximizeExpressionOfThree(self, nums: List[int]) -> int:
        a = sorted(nums)
        return a[-1] + a[-2] - a[0]  # two largest plus, smallest minus

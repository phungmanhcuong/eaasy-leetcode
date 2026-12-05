class Solution:
    def minimizeSum(self, nums: List[int]) -> int:
        a = sorted(nums)
        # the changed numbers copy others (low score 0); what is left decides the high score
        return min(a[-1] - a[2], a[-3] - a[0], a[-2] - a[1])

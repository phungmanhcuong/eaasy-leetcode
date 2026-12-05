class Solution:
    def maximumGap(self, nums: List[int]) -> int:
        a = sorted(nums)
        return max((a[i] - a[i - 1] for i in range(1, len(a))), default=0)

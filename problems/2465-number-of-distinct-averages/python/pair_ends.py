class Solution:
    def distinctAverages(self, nums: List[int]) -> int:
        a = sorted(nums)
        return len({a[i] + a[-1 - i] for i in range(len(a) // 2)})  # equal sums give equal averages

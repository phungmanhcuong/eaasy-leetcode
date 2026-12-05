class Solution:
    def maximumProduct(self, nums: List[int]) -> int:
        a = sorted(nums)
        # three largest, or the two most negative (a positive product) times the largest
        return max(a[-1] * a[-2] * a[-3], a[0] * a[1] * a[-1])

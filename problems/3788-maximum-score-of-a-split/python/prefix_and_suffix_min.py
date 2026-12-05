class Solution:
    def maximumScore(self, nums: List[int]) -> int:
        n = len(nums)
        suf_min = nums[:]  # smallest number from i to the end
        for i in range(n - 2, -1, -1):
            suf_min[i] = min(suf_min[i + 1], nums[i])
        best, prefix = -inf, 0
        for i in range(n - 1):  # split after index i
            prefix += nums[i]
            best = max(best, prefix - suf_min[i + 1])
        return best

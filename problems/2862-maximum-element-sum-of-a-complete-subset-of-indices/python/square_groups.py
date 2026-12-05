class Solution:
    def maximumSum(self, nums: List[int]) -> int:
        n = len(nums)
        best = 0
        for i in range(1, n + 1):  # group i: indexes i*1, i*4, i*9, ... (1-based)
            total, j = 0, 1
            while i * j * j <= n:
                total += nums[i * j * j - 1]
                j += 1
            best = max(best, total)
        return best

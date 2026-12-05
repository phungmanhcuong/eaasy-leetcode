class Solution:
    def splitArray(self, nums: List[int]) -> int:
        n = len(nums)
        inc = [True] * n  # nums[0..i] strictly increasing
        for i in range(1, n):
            inc[i] = inc[i - 1] and nums[i - 1] < nums[i]
        dec = [True] * n  # nums[i..n-1] strictly decreasing
        for i in range(n - 2, -1, -1):
            dec[i] = dec[i + 1] and nums[i] > nums[i + 1]
        total, left, best = sum(nums), 0, -1
        for i in range(n - 1):  # left = 0..i, right = i+1..n-1
            left += nums[i]
            if inc[i] and dec[i + 1]:
                diff = abs(left - (total - left))
                best = diff if best == -1 else min(best, diff)
        return best

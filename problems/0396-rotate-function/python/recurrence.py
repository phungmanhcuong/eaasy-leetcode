class Solution:
    def maxRotateFunction(self, nums: List[int]) -> int:
        n = len(nums)
        total = sum(nums)
        f = sum(i * x for i, x in enumerate(nums))  # F(0)
        best = f
        for k in range(1, n):
            # rotating right by one: every element gains one index (+total), except the last, which drops to 0
            f += total - n * nums[n - k]
            best = max(best, f)
        return best

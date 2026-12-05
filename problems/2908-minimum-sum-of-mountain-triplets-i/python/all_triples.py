class Solution:
    def minimumSum(self, nums: List[int]) -> int:
        n = len(nums)
        sums = [nums[i] + nums[j] + nums[k]
                for i in range(n) for j in range(i + 1, n) for k in range(j + 1, n)
                if nums[i] < nums[j] > nums[k]]  # a mountain: up, then down
        return min(sums, default=-1)

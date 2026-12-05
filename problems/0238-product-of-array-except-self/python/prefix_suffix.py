class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [1] * n
        for i in range(1, n):
            res[i] = res[i - 1] * nums[i - 1]  # product of everything to the left of i
        right = 1  # product of everything to the right of i
        for i in range(n - 1, -1, -1):
            res[i] *= right
            right *= nums[i]
        return res

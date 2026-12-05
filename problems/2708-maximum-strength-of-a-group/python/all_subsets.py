class Solution:
    def maxStrength(self, nums: List[int]) -> int:
        best = -inf
        n = len(nums)
        for mask in range(1, 1 << n):  # every non-empty group
            product = 1
            for i in range(n):
                if mask >> i & 1:
                    product *= nums[i]
            best = max(best, product)
        return best

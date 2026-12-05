class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        best = nums[0]
        left = right = 1  # products of the current zero-free block, read from the left and from the right
        for i in range(len(nums)):
            left = (left or 1) * nums[i]  # a zero starts a new block
            right = (right or 1) * nums[-1 - i]
            best = max(best, left, right)
        return best

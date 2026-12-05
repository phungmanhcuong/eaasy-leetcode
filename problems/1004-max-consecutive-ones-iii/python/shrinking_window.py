class Solution:
    def longestOnes(self, nums: List[int], k: int) -> int:
        best = zeros = left = 0  # zeros inside the window: the flips it needs
        for right, x in enumerate(nums):
            zeros += x == 0
            while zeros > k:  # over budget: give up elements on the left
                zeros -= nums[left] == 0
                left += 1
            best = max(best, right - left + 1)
        return best

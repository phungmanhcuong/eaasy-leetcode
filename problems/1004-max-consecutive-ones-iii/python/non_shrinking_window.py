class Solution:
    def longestOnes(self, nums: List[int], k: int) -> int:
        left = 0
        budget = k  # flips still available for the current window (negative: window invalid)
        for x in nums:
            budget -= x == 0
            if budget < 0:  # slide instead of shrinking: the window keeps its largest valid size
                budget += nums[left] == 0
                left += 1
        return len(nums) - left

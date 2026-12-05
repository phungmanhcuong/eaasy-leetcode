class Solution:
    def longestSubarray(self, nums: List[int]) -> int:
        left = zeros = best = 0
        for right, x in enumerate(nums):
            zeros += x == 0
            while zeros > 1:  # too many zeros: shrink from the left
                zeros -= nums[left] == 0
                left += 1
            best = max(best, right - left)  # window length minus the one deleted element
        return best

class Solution:
    def longestNiceSubarray(self, nums: List[int]) -> int:
        used = left = best = 0  # used: bits of the window, each from exactly one number
        for right, x in enumerate(nums):
            while used & x:
                used ^= nums[left]  # remove the leftmost number's bits
                left += 1
            used |= x
            best = max(best, right - left + 1)
        return best

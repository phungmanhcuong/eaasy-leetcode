class Solution:
    def minSubArrayLen(self, target: int, nums: List[int]) -> int:
        best = inf
        total = 0  # sum of nums[left..right]
        left = 0
        for right, x in enumerate(nums):
            total += x
            while total >= target:  # valid: record it and try a shorter window
                best = min(best, right - left + 1)
                total -= nums[left]
                left += 1
        return 0 if best == inf else best

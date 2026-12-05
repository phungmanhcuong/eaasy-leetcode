class Solution:
    def maxIncreasingSubarrays(self, nums: List[int]) -> int:
        prev, cur, best = 0, 1, 0
        for i in range(1, len(nums) + 1):
            if i < len(nums) and nums[i] > nums[i - 1]:
                cur += 1
            else:
                best = max(best, cur // 2, min(prev, cur))  # inside one run, or across two
                prev, cur = cur, 1
        return best

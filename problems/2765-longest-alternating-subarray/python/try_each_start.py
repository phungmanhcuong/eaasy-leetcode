class Solution:
    def alternatingSubarray(self, nums: List[int]) -> int:
        best = -1
        for i in range(len(nums) - 1):
            step, j = 1, i  # the next difference must be +1, then -1, then +1, ...
            while j + 1 < len(nums) and nums[j + 1] - nums[j] == step:
                j += 1
                step = -step
            if j > i:
                best = max(best, j - i + 1)
        return best

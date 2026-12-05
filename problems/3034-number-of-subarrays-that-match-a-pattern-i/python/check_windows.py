class Solution:
    def countMatchingSubarrays(self, nums: List[int], pattern: List[int]) -> int:
        steps = [(b > a) - (b < a) for a, b in zip(nums, nums[1:])]  # up = 1, same = 0, down = -1
        m = len(pattern)
        return sum(1 for i in range(len(steps) - m + 1) if steps[i:i + m] == pattern)

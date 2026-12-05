class Solution:
    def minimizeArrayValue(self, nums: List[int]) -> int:
        total = best = 0
        for i, x in enumerate(nums):
            total += x
            best = max(best, (total + i) // (i + 1))  # the first i + 1 numbers share at least this sum
        return best

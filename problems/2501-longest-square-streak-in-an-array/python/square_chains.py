class Solution:
    def longestSquareStreak(self, nums: List[int]) -> int:
        values = set(nums)
        best = -1
        for x in values:
            length, v = 1, x * x
            while v in values:  # the next square is also there
                length += 1
                v *= v
            if length >= 2:
                best = max(best, length)
        return best

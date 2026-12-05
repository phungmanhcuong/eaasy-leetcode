class Solution:
    def findMaxConsecutiveOnes(self, nums: List[int]) -> int:
        best = 0
        last_zero = -1  # index of the most recent 0 (the position before the array at the start)
        for i, x in enumerate(nums):
            if x == 0:
                last_zero = i
            else:
                best = max(best, i - last_zero)  # ones from last_zero + 1 to i
        return best

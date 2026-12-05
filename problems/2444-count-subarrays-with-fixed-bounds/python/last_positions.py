class Solution:
    def countSubarrays(self, nums: List[int], minK: int, maxK: int) -> int:
        count = 0
        bad = last_min = last_max = -1  # bad: the last index with a number outside [minK, maxK]
        for i, x in enumerate(nums):
            if x < minK or x > maxK:
                bad = i
            if x == minK:
                last_min = i
            if x == maxK:
                last_max = i
            count += max(0, min(last_min, last_max) - bad)  # starts after bad, at or before both
        return count

class Solution:
    def maxDistinctElements(self, nums: List[int], k: int) -> int:
        last, count = -inf, 0  # last: the last value given out
        for x in sorted(nums):
            v = max(last + 1, x - k)  # the smallest free value in range
            if v <= x + k:
                count += 1
                last = v
        return count

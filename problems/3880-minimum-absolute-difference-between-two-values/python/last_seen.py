class Solution:
    def minAbsoluteDifference(self, nums: List[int]) -> int:
        last = {1: -1, 2: -1}
        best = inf
        for i, x in enumerate(nums):
            if x in last:
                other = last[3 - x]  # the closest index of the other kind before i
                if other >= 0:
                    best = min(best, i - other)
                last[x] = i
        return -1 if best == inf else best

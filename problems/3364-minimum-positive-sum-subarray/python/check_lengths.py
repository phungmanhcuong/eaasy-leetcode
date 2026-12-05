class Solution:
    def minimumSumSubarray(self, nums: List[int], l: int, r: int) -> int:
        best = inf
        for i in range(len(nums)):
            total = 0
            for j in range(i, min(len(nums), i + r)):
                total += nums[j]
                if j - i + 1 >= l and total > 0:
                    best = min(best, total)
        return -1 if best == inf else best

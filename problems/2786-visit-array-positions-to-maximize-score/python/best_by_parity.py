class Solution:
    def maxScore(self, nums: List[int], x: int) -> int:
        best = [-inf, -inf]  # best score of a path ending on an even / odd number
        best[nums[0] % 2] = nums[0]  # we must start at index 0
        for v in nums[1:]:
            p = v % 2
            best[p] = max(best[p], max(best[p], best[1 - p] - x) + v)  # a switch costs x
        return max(best)

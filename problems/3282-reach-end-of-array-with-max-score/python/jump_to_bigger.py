class Solution:
    def findMaximumScore(self, nums: List[int]) -> int:
        total = best = 0  # best: the biggest number seen so far, the one we are "riding"
        for x in nums[:-1]:
            best = max(best, x)
            total += best  # each index passed scores the current biggest number
        return total

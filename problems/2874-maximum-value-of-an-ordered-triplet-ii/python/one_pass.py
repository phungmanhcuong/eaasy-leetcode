class Solution:
    def maximumTripletValue(self, nums: List[int]) -> int:
        best = best_diff = biggest = 0  # best_diff: largest nums[i] - nums[j] so far; biggest: largest nums[i]
        for x in nums:
            best = max(best, best_diff * x)  # x as nums[k]
            best_diff = max(best_diff, biggest - x)  # x as nums[j]
            biggest = max(biggest, x)  # x as nums[i]
        return best

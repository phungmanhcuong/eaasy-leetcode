class Solution:
    def minimumAverageDifference(self, nums: List[int]) -> int:
        n, total = len(nums), sum(nums)
        left, best, best_index = 0, inf, 0
        for i, x in enumerate(nums):
            left += x
            right_avg = (total - left) // (n - i - 1) if i < n - 1 else 0  # an empty right part counts as 0
            diff = abs(left // (i + 1) - right_avg)
            if diff < best:
                best, best_index = diff, i  # the smallest index wins ties
        return best_index

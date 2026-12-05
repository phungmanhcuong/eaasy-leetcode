class Solution:
    def maxSumTrionic(self, nums: List[int]) -> int:
        rise = fall = rise2 = best = -inf  # best sums ending here in each phase
        for a, b in zip(nums, nums[1:]):
            if a < b:
                rise, fall, rise2 = max(rise, a) + b, -inf, max(rise2, fall) + b  # extend or move to the next phase
            elif a > b:
                rise, fall, rise2 = -inf, max(fall, rise) + b, -inf
            else:
                rise = fall = rise2 = -inf  # equal neighbours: everything breaks
            best = max(best, rise2)
        return best

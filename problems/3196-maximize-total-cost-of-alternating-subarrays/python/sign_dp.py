class Solution:
    def maximumTotalCost(self, nums: List[int]) -> int:
        plus, minus = nums[0], -inf  # best total when the current number is added / subtracted
        for x in nums[1:]:
            # a plus can follow anything (new piece, or after a minus); a minus must follow a plus
            plus, minus = max(plus, minus) + x, plus - x
        return max(plus, minus)

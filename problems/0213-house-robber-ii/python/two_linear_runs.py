class Solution:
    def rob(self, nums: List[int]) -> int:
        def rob_row(houses: List[int]) -> int:
            """Problem 198 on houses standing in a row."""
            prev = cur = 0
            for money in houses:
                prev, cur = cur, max(cur, prev + money)
            return cur

        if len(nums) == 1:
            return nums[0]  # the two slices below would both be empty
        # the first and last house are neighbours: at most one of them is robbed
        return max(rob_row(nums[:-1]), rob_row(nums[1:]))

class Solution:
    def rob(self, nums: List[int]) -> int:
        n = len(nums)
        if n == 1:
            return nums[0]
        # two parallel rows of the DP: "first house robbed" and "first house not robbed"
        prev_with, cur_with = 0, nums[0]
        prev_without, cur_without = 0, 0
        for i in range(1, n):
            # with the first house robbed, house 1 and the last house may not be taken
            blocked = i == 1 or i == n - 1
            next_with = cur_with if blocked else max(cur_with, prev_with + nums[i])
            next_without = max(cur_without, prev_without + nums[i])
            prev_with, cur_with = cur_with, next_with
            prev_without, cur_without = cur_without, next_without
        return max(cur_with, cur_without)

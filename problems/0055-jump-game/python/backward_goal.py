class Solution:
    def canJump(self, nums: List[int]) -> bool:
        goal = len(nums) - 1  # the leftmost index known to reach the end
        for i in range(len(nums) - 2, -1, -1):
            if i + nums[i] >= goal:
                goal = i  # reaching i is now enough
        return goal == 0

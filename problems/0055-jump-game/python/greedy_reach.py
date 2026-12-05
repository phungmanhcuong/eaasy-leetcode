class Solution:
    def canJump(self, nums: List[int]) -> bool:
        reach = 0  # the furthest index reachable from the cells seen so far
        for i, jump in enumerate(nums):
            if i > reach:
                return False  # this cell cannot be reached, so nothing after it can
            reach = max(reach, i + jump)
        return True

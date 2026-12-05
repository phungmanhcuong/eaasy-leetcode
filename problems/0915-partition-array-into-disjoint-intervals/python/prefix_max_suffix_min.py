class Solution:
    def partitionDisjoint(self, nums: List[int]) -> int:
        n = len(nums)
        min_right = nums[:]  # min_right[i]: smallest value in nums[i:]
        for i in range(n - 2, -1, -1):
            min_right[i] = min(nums[i], min_right[i + 1])
        max_left = -inf
        for i in range(n - 1):
            max_left = max(max_left, nums[i])
            if max_left <= min_right[i + 1]:
                return i + 1  # the first valid cut gives the shortest left part
        return n  # not reached: a valid partition is guaranteed

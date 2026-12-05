class Solution:
    def countOperationsToEmptyArray(self, nums: List[int]) -> int:
        n = len(nums)
        order = sorted(range(n), key=lambda i: nums[i])  # the removal order
        ops = n  # every number is removed once
        for i in range(1, n):
            if order[i] < order[i - 1]:
                ops += n - i  # wrap around: every number still left moves to the back once
        return ops

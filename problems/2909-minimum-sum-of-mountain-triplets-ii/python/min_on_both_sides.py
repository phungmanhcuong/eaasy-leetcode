class Solution:
    def minimumSum(self, nums: List[int]) -> int:
        n = len(nums)
        right_min = [inf] * n  # smallest number after index j
        for j in range(n - 2, -1, -1):
            right_min[j] = min(right_min[j + 1], nums[j + 1])
        left_min = inf  # smallest number before index j
        best = inf
        for j, x in enumerate(nums):
            if left_min < x and right_min[j] < x:  # x can be the peak
                best = min(best, left_min + x + right_min[j])
            left_min = min(left_min, x)
        return -1 if best == inf else best

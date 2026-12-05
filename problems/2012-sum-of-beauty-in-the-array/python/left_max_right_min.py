class Solution:
    def sumOfBeauties(self, nums: List[int]) -> int:
        n = len(nums)
        right_min = [inf] * n  # smallest value to the right of i
        for i in range(n - 2, -1, -1):
            right_min[i] = min(right_min[i + 1], nums[i + 1])
        left_max, total = nums[0], 0  # largest value to the left of i
        for i in range(1, n - 1):
            if left_max < nums[i] < right_min[i]:
                total += 2  # bigger than everything before, smaller than everything after
            elif nums[i - 1] < nums[i] < nums[i + 1]:
                total += 1  # only between its neighbours
            left_max = max(left_max, nums[i])
        return total

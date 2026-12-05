class Solution:
    def findValidElements(self, nums: List[int]) -> List[int]:
        n = len(nums)
        right_max = [0] * (n + 1)  # largest among nums[i:]; 0 past the end
        for i in range(n - 1, -1, -1):
            right_max[i] = max(right_max[i + 1], nums[i])
        res, left_max = [], 0  # numbers are at least 1
        for i, x in enumerate(nums):
            if x > left_max or x > right_max[i + 1]:
                res.append(x)  # beats one whole side
            left_max = max(left_max, x)
        return res

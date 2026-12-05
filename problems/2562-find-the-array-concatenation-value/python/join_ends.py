class Solution:
    def findTheArrayConcVal(self, nums: List[int]) -> int:
        total, i, j = 0, 0, len(nums) - 1
        while i < j:
            total += int(str(nums[i]) + str(nums[j]))  # "first" followed by "last"
            i, j = i + 1, j - 1
        if i == j:
            total += nums[i]  # the middle one is added alone
        return total

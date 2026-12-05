class Solution:
    def isIdealPermutation(self, nums: List[int]) -> bool:
        max_before = -1  # maximum of nums[0 .. i - 2]
        for i in range(2, len(nums)):
            max_before = max(max_before, nums[i - 2])
            if max_before > nums[i]:
                return False  # a global inversion between non-neighbours
        return True

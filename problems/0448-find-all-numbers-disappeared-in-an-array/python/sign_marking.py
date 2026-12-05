class Solution:
    def findDisappearedNumbers(self, nums: List[int]) -> List[int]:
        for x in nums:
            v = abs(x)  # the value originally stored here
            if nums[v - 1] > 0:
                nums[v - 1] = -nums[v - 1]  # mark: value v is present
        res = [i + 1 for i, x in enumerate(nums) if x > 0]  # nobody pointed at these cells
        for i, x in enumerate(nums):
            nums[i] = abs(x)  # restore the input
        return res

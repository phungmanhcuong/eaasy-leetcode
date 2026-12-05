class Solution:
    def findDuplicates(self, nums: List[int]) -> List[int]:
        res = []
        for x in nums:
            v = abs(x)  # the value originally stored here
            if nums[v - 1] < 0:
                res.append(v)  # index v - 1 was already marked: v has been seen before
            else:
                nums[v - 1] = -nums[v - 1]  # mark "v has been seen"
        for i, x in enumerate(nums):
            nums[i] = abs(x)  # restore the input
        return res

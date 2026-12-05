class Solution:
    def arrayChange(self, nums: List[int], operations: List[List[int]]) -> List[int]:
        nums = nums[:]
        where = {x: i for i, x in enumerate(nums)}  # value -> its index (values stay distinct)
        for old, new in operations:
            i = where.pop(old)
            nums[i] = new
            where[new] = i
        return nums

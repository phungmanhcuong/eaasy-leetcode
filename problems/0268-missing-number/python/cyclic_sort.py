class Solution:
    def missingNumber(self, nums: List[int]) -> int:
        n = len(nums)
        for i in range(n):
            while nums[i] < n and nums[i] != i:  # the value n has no home; leave it where it is
                home = nums[i]
                nums[i], nums[home] = nums[home], home
        for i in range(n):
            if nums[i] != i:
                return i  # this index did not get its own value
        return n

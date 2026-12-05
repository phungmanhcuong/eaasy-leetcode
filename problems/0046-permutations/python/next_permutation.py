class Solution:
    def permute(self, nums: List[int]) -> List[List[int]]:
        nums.sort()  # the first arrangement in dictionary order
        res = [nums[:]]
        while True:
            # step to the next arrangement (problem 31)
            i = len(nums) - 2
            while i >= 0 and nums[i] >= nums[i + 1]:
                i -= 1
            if i < 0:
                return res
            j = len(nums) - 1
            while nums[j] <= nums[i]:
                j -= 1
            nums[i], nums[j] = nums[j], nums[i]
            nums[i + 1:] = reversed(nums[i + 1:])
            res.append(nums[:])

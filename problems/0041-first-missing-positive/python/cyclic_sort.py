class Solution:
    def firstMissingPositive(self, nums: List[int]) -> int:
        n = len(nums)
        for i in range(n):
            # send the value at i to its home index (value v lives at v - 1) until i holds something
            # that has no home here or is already at home; the last test also stops on duplicates
            while 1 <= nums[i] <= n and nums[nums[i] - 1] != nums[i]:
                home = nums[i] - 1
                nums[i], nums[home] = nums[home], nums[i]
        for i in range(n):
            if nums[i] != i + 1:
                return i + 1  # the first index that does not hold its own value
        return n + 1

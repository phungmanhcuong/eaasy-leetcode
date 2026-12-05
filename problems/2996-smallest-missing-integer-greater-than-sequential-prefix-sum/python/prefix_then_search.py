class Solution:
    def missingInteger(self, nums: List[int]) -> int:
        total = nums[0]
        for i in range(1, len(nums)):
            if nums[i] != nums[i - 1] + 1:
                break
            total += nums[i]  # the prefix that goes up by 1
        have = set(nums)
        while total in have:
            total += 1
        return total

class Solution:
    def centeredSubarrays(self, nums: List[int]) -> int:
        count = 0
        for i in range(len(nums)):
            values, total = set(), 0
            for j in range(i, len(nums)):
                values.add(nums[j])
                total += nums[j]
                count += total in values  # the sum equals one of its numbers
        return count

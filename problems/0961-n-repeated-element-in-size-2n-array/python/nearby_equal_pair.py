class Solution:
    def repeatedNTimes(self, nums: List[int]) -> int:
        for gap in (1, 2, 3):
            for i in range(len(nums) - gap):
                if nums[i] == nums[i + gap]:
                    return nums[i]  # two equal values at distance 1, 2 or 3 must exist
        return -1  # not reached

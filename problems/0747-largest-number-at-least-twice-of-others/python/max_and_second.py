class Solution:
    def dominantIndex(self, nums: List[int]) -> int:
        best = 0  # index of the largest value
        second = -1  # value of the second largest (values are non-negative)
        for i in range(1, len(nums)):
            if nums[i] > nums[best]:
                second = nums[best]  # the old maximum becomes the runner-up
                best = i
            elif nums[i] > second:
                second = nums[i]
        return best if nums[best] >= 2 * second else -1  # beating the runner-up is enough

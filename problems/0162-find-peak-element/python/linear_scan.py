class Solution:
    def findPeakElement(self, nums: List[int]) -> int:
        for i in range(len(nums) - 1):
            if nums[i] > nums[i + 1]:
                return i  # the values rose all the way up to i (or i is 0) and now fall
        return len(nums) - 1  # never fell: the last element is a peak

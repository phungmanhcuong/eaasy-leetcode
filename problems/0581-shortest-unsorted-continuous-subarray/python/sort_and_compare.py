class Solution:
    def findUnsortedSubarray(self, nums: List[int]) -> int:
        ordered = sorted(nums)
        diff = [i for i in range(len(nums)) if nums[i] != ordered[i]]  # positions not in their final place
        return diff[-1] - diff[0] + 1 if diff else 0

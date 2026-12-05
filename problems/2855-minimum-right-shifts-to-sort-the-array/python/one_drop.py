class Solution:
    def minimumRightShifts(self, nums: List[int]) -> int:
        n = len(nums)
        drops = [i for i in range(1, n) if nums[i] < nums[i - 1]]  # places where the numbers go down
        if not drops:
            return 0  # already sorted
        if len(drops) > 1 or nums[-1] > nums[0]:
            return -1  # not a rotated sorted array
        return n - drops[0]

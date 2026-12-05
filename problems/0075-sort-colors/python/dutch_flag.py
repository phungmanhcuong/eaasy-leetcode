class Solution:
    def sortColors(self, nums: List[int]) -> None:
        # nums[:low] are 0, nums[low:mid] are 1, nums[mid:high + 1] unknown, nums[high + 1:] are 2
        low = mid = 0
        high = len(nums) - 1
        while mid <= high:
            if nums[mid] == 0:
                nums[low], nums[mid] = nums[mid], nums[low]
                low += 1
                mid += 1  # what came back from `low` is a 1 (or mid itself): safe to pass
            elif nums[mid] == 2:
                nums[mid], nums[high] = nums[high], nums[mid]
                high -= 1  # what came back from `high` is unknown: look at it again
            else:
                mid += 1

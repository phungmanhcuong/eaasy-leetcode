class Solution:
    def findMin(self, nums: List[int]) -> int:
        lo, hi = 0, len(nums) - 1
        while lo < hi:
            mid = (lo + hi) // 2
            if nums[mid] > nums[hi]:
                lo = mid + 1  # the drop is to the right of mid
            elif nums[mid] < nums[hi]:
                hi = mid  # mid..hi is rising: the minimum is mid or to its left
            else:
                hi -= 1  # equal: cannot tell; nums[hi] has a copy at mid, so dropping it loses nothing
        return nums[lo]

class Solution:
    def singleNonDuplicate(self, nums: List[int]) -> int:
        lo, hi = 0, len(nums) - 1
        while lo < hi:
            mid = (lo + hi) // 2
            if mid % 2 == 1:
                mid -= 1  # look at an even index: the first slot of a pair, if nothing is disturbed yet
            if nums[mid] == nums[mid + 1]:
                lo = mid + 2  # this pair is intact: the single element is further right
            else:
                hi = mid  # the pairing is already broken here: the single is at mid or to the left
        return nums[lo]

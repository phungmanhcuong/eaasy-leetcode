class Solution:
    def findDuplicate(self, nums: List[int]) -> int:
        lo, hi = 1, len(nums) - 1  # the values are 1..n with n = length - 1
        while lo < hi:
            mid = (lo + hi) // 2
            count = sum(1 for x in nums if x <= mid)
            if count > mid:
                hi = mid  # more than mid numbers squeezed into 1..mid: the duplicate is there
            else:
                lo = mid + 1
        return lo

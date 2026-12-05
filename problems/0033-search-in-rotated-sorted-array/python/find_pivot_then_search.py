class Solution:
    def search(self, nums: List[int], target: int) -> int:
        n = len(nums)
        # 1. index of the smallest value: the first position whose value is <= the last value
        lo, hi = 0, n - 1
        while lo < hi:
            mid = (lo + hi) // 2
            if nums[mid] <= nums[-1]:
                hi = mid
            else:
                lo = mid + 1
        pivot = lo
        # 2. ordinary binary search in the side that can hold the target
        if target <= nums[-1]:
            lo, hi = pivot, n
        else:
            lo, hi = 0, pivot
        i = bisect_left(nums, target, lo, hi)
        return i if i < hi and nums[i] == target else -1

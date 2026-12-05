class Solution:
    def peakIndexInMountainArray(self, arr: List[int]) -> int:
        lo, hi = 0, len(arr) - 1
        while lo < hi:
            mid = (lo + hi) // 2  # mid < hi, so mid + 1 is a valid index
            if arr[mid] < arr[mid + 1]:
                lo = mid + 1  # still climbing: the peak is to the right of mid
            else:
                hi = mid  # descending: the peak is mid or to its left
        return lo

class Solution:
    def containsNearbyAlmostDuplicate(self, nums: List[int], indexDiff: int, valueDiff: int) -> bool:
        window = []  # the values at the last indexDiff indices, kept sorted
        for i, x in enumerate(nums):
            pos = bisect_left(window, x - valueDiff)  # the smallest value that is not too far below x
            if pos < len(window) and window[pos] <= x + valueDiff:
                return True  # and it is not too far above either
            insort(window, x)
            if i >= indexDiff:
                window.pop(bisect_left(window, nums[i - indexDiff]))  # that index leaves the window
        return False

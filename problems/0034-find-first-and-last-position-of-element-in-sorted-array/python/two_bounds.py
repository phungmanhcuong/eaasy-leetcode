class Solution:
    def searchRange(self, nums: List[int], target: int) -> List[int]:
        def lower_bound(x: int) -> int:
            """The first index whose value is >= x; len(nums) when there is none."""
            lo, hi = 0, len(nums)  # the answer lies in [lo, hi]
            while lo < hi:
                mid = (lo + hi) // 2
                if nums[mid] < x:
                    lo = mid + 1
                else:
                    hi = mid
            return lo

        first = lower_bound(target)
        if first == len(nums) or nums[first] != target:
            return [-1, -1]
        # the last target sits just before the first value greater than target
        return [first, lower_bound(target + 1) - 1]

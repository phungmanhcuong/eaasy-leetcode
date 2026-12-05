class Solution:
    def search(self, nums: List[int], target: int) -> int:
        lo, hi = 0, len(nums)  # the answer (first index with nums[i] >= target) lies in [lo, hi]
        while lo < hi:
            mid = (lo + hi) // 2
            if nums[mid] < target:
                lo = mid + 1
            else:
                hi = mid  # mid may be the first such index: keep it
        return lo if lo < len(nums) and nums[lo] == target else -1

class Solution:
    def minAbsoluteSumDiff(self, nums1: List[int], nums2: List[int]) -> int:
        sorted1 = sorted(nums1)
        total = best_saving = 0
        for a, b in zip(nums1, nums2):
            diff = abs(a - b)
            total += diff
            i = bisect_left(sorted1, b)  # the closest values from above and below
            if i < len(sorted1):
                best_saving = max(best_saving, diff - (sorted1[i] - b))
            if i:
                best_saving = max(best_saving, diff - (b - sorted1[i - 1]))
        return (total - best_saving) % 1_000_000_007

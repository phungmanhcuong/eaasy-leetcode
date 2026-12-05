class Solution:
    def maximumsSplicedArray(self, nums1: List[int], nums2: List[int]) -> int:
        def best_total(a: List[int], b: List[int]) -> int:
            """The best sum of a after swapping in one stretch of b (or nothing)."""
            gain = best_gain = 0  # gain: the best gain of a stretch ending here
            for x, y in zip(a, b):
                gain = max(0, gain) + (y - x)  # Kadane on the differences
                best_gain = max(best_gain, gain)
            return sum(a) + best_gain

        return max(best_total(nums1, nums2), best_total(nums2, nums1))

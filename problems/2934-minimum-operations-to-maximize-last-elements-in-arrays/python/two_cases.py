class Solution:
    def minOperations(self, nums1: List[int], nums2: List[int]) -> int:
        def count(last_a: int, last_b: int) -> int:
            """Swaps needed so every earlier pair fits under the two last values (or -1)."""
            swaps = 0
            for a, b in zip(nums1[:-1], nums2[:-1]):
                if a <= last_a and b <= last_b:
                    continue  # fine as it is
                if b <= last_a and a <= last_b:
                    swaps += 1  # fine after a swap
                else:
                    return -1
            return swaps

        keep = count(nums1[-1], nums2[-1])  # last pair stays
        swap = count(nums2[-1], nums1[-1])  # last pair swaps
        options = [v for v in (keep, swap + 1 if swap >= 0 else -1) if v >= 0]
        return min(options) if options else -1

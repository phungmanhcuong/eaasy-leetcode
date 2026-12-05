class Solution:
    def advantageCount(self, nums1: List[int], nums2: List[int]) -> List[int]:
        n = len(nums1)
        pool = sorted(nums1)
        lo, hi = 0, n - 1  # smallest and largest number still available
        res = [0] * n
        for idx in sorted(range(n), key=lambda i: -nums2[i]):  # nums2 from its largest value down
            if pool[hi] > nums2[idx]:
                res[idx] = pool[hi]  # our best beats their best remaining: use it
                hi -= 1
            else:
                res[idx] = pool[lo]  # nothing can beat it: lose with the weakest number
                lo += 1
        return res

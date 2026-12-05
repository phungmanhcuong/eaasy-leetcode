class Solution:
    def countPairs(self, nums: List[int], target: int) -> int:
        a = sorted(nums)
        pairs, lo, hi = 0, 0, len(a) - 1
        while lo < hi:
            if a[lo] + a[hi] < target:
                pairs += hi - lo  # a[lo] works with every number from lo + 1 to hi
                lo += 1
            else:
                hi -= 1  # a[hi] is too big for anything left
        return pairs

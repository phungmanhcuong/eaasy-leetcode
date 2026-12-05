class Solution:
    def numSubseq(self, nums: List[int], target: int) -> int:
        mod = 1_000_000_007
        a = sorted(nums)
        lo, hi = 0, len(a) - 1
        count = 0
        while lo <= hi:
            if a[lo] + a[hi] > target:
                hi -= 1  # a[hi] is too big even with the smallest value
            else:
                count += pow(2, hi - lo, mod)  # a[lo] is the minimum; each of a[lo+1..hi] may be in or out
                lo += 1
        return count % mod

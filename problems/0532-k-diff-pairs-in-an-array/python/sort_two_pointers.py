class Solution:
    def findPairs(self, nums: List[int], k: int) -> int:
        a = sorted(nums)
        n = len(a)
        pairs = 0
        lo, hi = 0, 1
        while lo < n and hi < n:
            if hi <= lo:
                hi = lo + 1  # a pair needs two different positions, with hi to the right of lo
            elif a[hi] - a[lo] < k:
                hi += 1  # gap too small: widen
            elif a[hi] - a[lo] > k:
                lo += 1  # gap too large: narrow
            else:
                pairs += 1
                low = a[lo]
                while lo < n and a[lo] == low:
                    lo += 1  # skip every copy of the smaller value: the pair is counted once
        return pairs

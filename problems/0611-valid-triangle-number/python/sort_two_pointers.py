class Solution:
    def triangleNumber(self, nums: List[int]) -> int:
        a = sorted(nums)
        count = 0
        for k in range(len(a) - 1, 1, -1):  # a[k] is the longest side
            lo, hi = 0, k - 1
            longest = a[k]
            while lo < hi:
                if a[lo] + a[hi] > longest:
                    count += hi - lo  # every index between lo and hi - 1 also works with hi
                    hi -= 1
                else:
                    lo += 1  # too short even with the largest partner available
        return count

class Solution:
    def minOperationsToMakeMedianK(self, nums: List[int], k: int) -> int:
        a = sorted(nums)
        m = len(a) // 2  # the median (upper middle for even length)
        raise_up = sum(k - x for x in a[m:] if x < k)  # the median and bigger ones still too small
        lower = sum(x - k for x in a[:m + 1] if x > k)  # the median and smaller ones still too big
        return raise_up + lower

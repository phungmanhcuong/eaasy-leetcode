class Solution:
    def minRemoval(self, nums: List[int], k: int) -> int:
        a = sorted(nums)
        keep = i = 0
        for j, x in enumerate(a):
            while x > a[i] * k:
                i += 1  # the smallest is too small for this largest
            keep = max(keep, j - i + 1)
        return len(a) - keep

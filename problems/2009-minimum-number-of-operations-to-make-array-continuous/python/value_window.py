class Solution:
    def minOperations(self, nums: List[int]) -> int:
        n = len(nums)
        u = sorted(set(nums))  # duplicates must change anyway
        keep = left = 0
        for right, v in enumerate(u):
            while v - u[left] > n - 1:  # the final range has width n - 1
                left += 1
            keep = max(keep, right - left + 1)
        return n - keep

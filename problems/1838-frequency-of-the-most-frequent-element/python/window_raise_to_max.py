class Solution:
    def maxFrequency(self, nums: List[int], k: int) -> int:
        a = sorted(nums)
        total = left = 0  # total: sum of the window
        best = 1
        for right, x in enumerate(a):
            total += x
            while x * (right - left + 1) - total > k:  # cost to raise every number in the window up to x
                total -= a[left]
                left += 1
            best = max(best, right - left + 1)
        return best

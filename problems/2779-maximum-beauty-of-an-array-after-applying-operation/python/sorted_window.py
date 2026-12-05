class Solution:
    def maximumBeauty(self, nums: List[int], k: int) -> int:
        a = sorted(nums)
        best = left = 0
        for right, x in enumerate(a):
            while x - a[left] > 2 * k:
                left += 1  # too far apart to meet in the middle
            best = max(best, right - left + 1)
        return best

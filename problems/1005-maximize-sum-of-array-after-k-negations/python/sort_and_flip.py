class Solution:
    def largestSumAfterKNegations(self, nums: List[int], k: int) -> int:
        a = sorted(nums)
        for i, x in enumerate(a):
            if k == 0 or x >= 0:
                break
            a[i] = -x  # the most negative values gain the most
            k -= 1
        # pairs of leftover flips cancel on one element; a single one costs twice the smallest value
        return sum(a) - (2 * min(a) if k % 2 else 0)

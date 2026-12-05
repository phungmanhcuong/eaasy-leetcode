class Solution:
    def minCostToEqualizeArray(self, nums: List[int], cost1: int, cost2: int) -> int:
        mod = 1_000_000_007
        n, hi, lo = len(nums), max(nums), min(nums)
        gaps = hi * n - sum(nums)  # +1s needed to reach max
        if 2 * cost1 <= cost2 or n <= 2:
            return gaps * cost1 % mod  # pairs never help (or cannot help with 2 numbers)
        best = inf
        for t in range(hi, 2 * hi + 1):  # final value
            total = gaps + (t - hi) * n  # +1s needed in all
            biggest = (hi - lo) + (t - hi)  # +1s needed by the smallest number
            if biggest <= total - biggest:
                cost = total // 2 * cost2 + total % 2 * cost1  # almost everything pairs up
            else:
                pairs = total - biggest  # the smallest number pairs with everyone else
                cost = pairs * cost2 + (biggest - pairs) * cost1
            best = min(best, cost)
        return best % mod

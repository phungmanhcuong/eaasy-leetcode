class Solution:
    def minArraySum(self, nums: List[int], k: int) -> int:
        best_by_rem = [inf] * k  # smallest best[j] among prefixes with this remainder
        best_by_rem[0] = 0  # the empty prefix
        best = prefix = 0
        for x in nums:
            prefix += x
            r = prefix % k
            best = min(best + x, best_by_rem[r])  # keep x, or delete back to a same-remainder prefix
            best_by_rem[r] = min(best_by_rem[r], best)
        return best

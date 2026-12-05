class Solution:
    def kConcatenationMaxSum(self, arr: List[int], k: int) -> int:
        total = sum(arr)
        best_prefix = max(0, max(accumulate(arr)))  # best sum of a (possibly empty) prefix
        best_suffix = max(0, max(accumulate(reversed(arr))))
        best_inside = current = 0  # best subarray inside one copy (possibly empty)
        for x in arr:
            current = max(current + x, 0)
            best_inside = max(best_inside, current)
        best = best_inside
        if k >= 2:
            # a suffix of one copy, whole copies in between (only if they help), a prefix of another copy
            best = max(best, best_suffix + best_prefix + (k - 2) * max(total, 0))
        return best % 1_000_000_007

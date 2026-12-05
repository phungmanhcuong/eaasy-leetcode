class Solution:
    def kConcatenationMaxSum(self, arr: List[int], k: int) -> int:
        best = current = 0  # the empty subarray is allowed
        for x in arr * min(k, 2):  # Kadane over one or two copies
            current = max(current + x, 0)
            best = max(best, current)
        total = sum(arr)
        if k > 2 and total > 0:
            best += (k - 2) * total  # every additional whole copy in the middle adds the total
        return best % 1_000_000_007

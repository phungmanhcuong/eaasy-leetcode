class Solution:
    def maxValue(self, n: int, index: int, maxSum: int) -> int:
        def cost(peak: int, length: int) -> int:
            """Smallest sum of the peak plus `length` numbers beside it, each 1 less but at least 1."""
            if length >= peak - 1:  # falls all the way to 1, then stays at 1
                return peak * (peak + 1) // 2 + (length - (peak - 1))
            low = peak - length  # the last value beside the peak
            return (peak + low) * (length + 1) // 2

        lo, hi = 1, maxSum
        while lo < hi:  # the largest peak whose cheapest array fits in maxSum
            mid = (lo + hi + 1) // 2
            if cost(mid, index) + cost(mid, n - 1 - index) - mid <= maxSum:  # the peak is counted twice
                lo = mid
            else:
                hi = mid - 1
        return lo

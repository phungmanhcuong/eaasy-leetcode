class Solution:
    def preimageSizeFZF(self, k: int) -> int:
        def zeros(x: int) -> int:
            """Number of trailing zeros of x!: the exponent of 5 in x!."""
            count = 0
            while x:
                x //= 5
                count += x
            return count

        lo, hi = 0, 5 * k + 5  # zeros(5k) >= k, so the answer cannot lie beyond
        while lo < hi:
            mid = (lo + hi) // 2
            if zeros(mid) >= k:
                hi = mid
            else:
                lo = mid + 1
        return 5 if zeros(lo) == k else 0  # if k is attained, it is attained by five consecutive numbers

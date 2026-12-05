class Solution:
    def preimageSizeFZF(self, k: int) -> int:
        def zeros(x: int) -> int:
            count = 0
            while x:
                x //= 5
                count += x
            return count

        def count_at_most(limit: int) -> int:
            """How many x >= 0 have at most `limit` trailing zeros in x!."""
            if limit < 0:
                return 0
            lo, hi = 0, 5 * limit + 5
            while lo < hi:  # first x with more than `limit` zeros
                mid = (lo + hi) // 2
                if zeros(mid) > limit:
                    hi = mid
                else:
                    lo = mid + 1
            return lo

        return count_at_most(k) - count_at_most(k - 1)

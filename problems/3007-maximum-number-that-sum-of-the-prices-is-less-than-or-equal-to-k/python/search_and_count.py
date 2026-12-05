class Solution:
    def findMaximumNumber(self, k: int, x: int) -> int:
        def price(num: int) -> int:
            """Set bits at positions x, 2x, 3x, ... (1-based) over all numbers 1..num."""
            total = 0
            for b in range(x - 1, 55, x):  # 0-based bit b is position b + 1
                cycle = 1 << (b + 1)  # the bit repeats with this period
                total += (num + 1) // cycle * (cycle // 2)  # whole periods: half of each has the bit
                total += max(0, (num + 1) % cycle - cycle // 2)  # the last partial period
            return total

        lo, hi = 0, 1 << 50  # the total price is already far above k here
        while lo < hi:
            mid = (lo + hi + 1) // 2
            if price(mid) <= k:
                lo = mid
            else:
                hi = mid - 1
        return lo

class Solution:
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:
        def lcm(x: int, y: int) -> int:
            return x // gcd(x, y) * y

        ab, ac, bc = lcm(a, b), lcm(a, c), lcm(b, c)
        abc = lcm(ab, c)

        def count(x: int) -> int:
            """Numbers in [1, x] divisible by a, b or c."""
            return x // a + x // b + x // c - x // ab - x // ac - x // bc + x // abc

        lo, hi = 1, 2_000_000_000  # the answer is guaranteed to be at most 2 * 10^9
        while lo < hi:
            mid = (lo + hi) // 2
            if count(mid) >= n:
                hi = mid  # the n-th such number is at most mid
            else:
                lo = mid + 1
        return lo

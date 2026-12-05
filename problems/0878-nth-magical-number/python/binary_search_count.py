class Solution:
    def nthMagicalNumber(self, n: int, a: int, b: int) -> int:
        lcm = a * b // gcd(a, b)
        lo, hi = 1, n * min(a, b)  # the n-th multiple of the smaller number is certainly enough
        while lo < hi:
            mid = (lo + hi) // 2
            # magical numbers <= mid: multiples of a, plus multiples of b, minus those counted twice
            if mid // a + mid // b - mid // lcm >= n:
                hi = mid
            else:
                lo = mid + 1
        return lo % 1_000_000_007

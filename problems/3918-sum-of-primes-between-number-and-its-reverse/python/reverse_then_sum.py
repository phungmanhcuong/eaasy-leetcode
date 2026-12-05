class Solution:
    def sumOfPrimesInRange(self, n: int) -> int:
        r = int(str(n)[::-1])  # digits in reverse order (leading zeros drop off)
        lo, hi = min(n, r), max(n, r)

        def is_prime(v: int) -> bool:
            return v >= 2 and all(v % d for d in range(2, isqrt(v) + 1))

        return sum(v for v in range(lo, hi + 1) if is_prime(v))

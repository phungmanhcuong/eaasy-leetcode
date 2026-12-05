class Solution:
    def kthFactor(self, n: int, k: int) -> int:
        small = [d for d in range(1, isqrt(n) + 1) if n % d == 0]  # small divisors, increasing
        large = [n // d for d in reversed(small) if d * d != n]  # their partners, increasing; no square twice
        divisors = small + large
        return divisors[k - 1] if k <= len(divisors) else -1

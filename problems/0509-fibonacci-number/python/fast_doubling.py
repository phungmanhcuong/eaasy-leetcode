class Solution:
    def fib(self, n: int) -> int:
        def pair(k: int) -> Tuple[int, int]:
            """Returns (F(k), F(k + 1))."""
            if k == 0:
                return 0, 1
            a, b = pair(k // 2)  # F(m), F(m + 1) with m = k // 2
            even = a * (2 * b - a)  # F(2m)
            odd = a * a + b * b  # F(2m + 1)
            return (even, odd) if k % 2 == 0 else (odd, even + odd)

        return pair(n)[0]

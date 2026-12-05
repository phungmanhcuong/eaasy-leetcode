class Solution:
    def countGoodStrings(self, n: int) -> int:
        mod = 10**9 + 7

        def fib(k: int):
            """(F(k), F(k + 1)) mod mod by fast doubling."""
            if k == 0:
                return 0, 1
            a, b = fib(k // 2)
            c = a * (2 * b - a) % mod  # F(2m)
            d = (a * a + b * b) % mod  # F(2m + 1)
            return (c, d) if k % 2 == 0 else (d, (c + d) % mod)

        return 2 * fib(n)[0] % mod  # first letter (2 ways) times splits into odd runs

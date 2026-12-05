class Solution:
    def numTilings(self, n: int) -> int:
        mod = 1_000_000_007
        if n <= 2:
            return n
        a, b, c = 1, 1, 2  # f(i - 3), f(i - 2), f(i - 1), starting from f(0) = 1
        for _ in range(3, n + 1):
            a, b, c = b, c, (2 * c + a) % mod
        return c

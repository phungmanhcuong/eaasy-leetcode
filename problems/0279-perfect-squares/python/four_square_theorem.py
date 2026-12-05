class Solution:
    def numSquares(self, n: int) -> int:
        def is_square(x: int) -> bool:
            return isqrt(x) ** 2 == x

        if is_square(n):
            return 1
        if any(is_square(n - a * a) for a in range(1, isqrt(n) + 1)):
            return 2
        m = n
        while m % 4 == 0:
            m //= 4  # remove factors of 4
        return 4 if m % 8 == 7 else 3  # Legendre: exactly the numbers 4^a (8b + 7) need four squares

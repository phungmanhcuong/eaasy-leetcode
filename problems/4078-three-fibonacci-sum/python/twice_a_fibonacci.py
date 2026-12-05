class Solution:
    def threeFibonacciSum(self, n: int) -> bool:
        if n % 2:
            return False  # the sum is always 2 * F(i + 2)
        half, a, b = n // 2, 1, 2  # F(2) = 1, F(3) = 2, ...
        while a < half:
            a, b = b, a + b
        return a == half

class Solution:
    def sumBase(self, n: int, k: int) -> int:
        total = 0
        while n:
            n, digit = divmod(n, k)  # the last digit in base k
            total += digit
        return total

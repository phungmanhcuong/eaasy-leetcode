class Solution:
    def divide(self, dividend: int, divisor: int) -> int:
        INT_MAX, INT_MIN = 2**31 - 1, -(2**31)
        if dividend == INT_MIN and divisor == -1:
            return INT_MAX
        negative = (dividend < 0) != (divisor < 0)
        a, b = abs(dividend), abs(divisor)
        quotient = 0
        while a >= b:  # the divisor still fits
            chunk, count = b, 1  # chunk = b * count, doubled while it still fits
            while chunk + chunk <= a:
                chunk += chunk
                count += count
            a -= chunk
            quotient += count
        return -quotient if negative else quotient

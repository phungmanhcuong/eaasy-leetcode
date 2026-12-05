class Solution:
    def divide(self, dividend: int, divisor: int) -> int:
        INT_MAX, INT_MIN = 2**31 - 1, -(2**31)
        if dividend == INT_MIN and divisor == -1:
            return INT_MAX  # the only quotient that does not fit: 2^31
        negative = (dividend < 0) != (divisor < 0)
        a, b = abs(dividend), abs(divisor)  # Python integers do not overflow
        quotient = 0
        for shift in range(31, -1, -1):
            if (b << shift) <= a:  # does b * 2^shift fit into what is left?
                a -= b << shift
                quotient += 1 << shift
        return -quotient if negative else quotient

class Solution:
    def reverse(self, x: int) -> int:
        INT_MAX = 2**31 - 1
        sign = -1 if x < 0 else 1
        x = abs(x)  # Python's % and // round towards minus infinity, so work on the absolute value
        res = 0
        while x:
            x, digit = divmod(x, 10)
            # the same test a 32-bit machine needs: would res * 10 + digit pass the limit?
            if res > (INT_MAX - digit) // 10:
                return 0
            res = res * 10 + digit
        return sign * res

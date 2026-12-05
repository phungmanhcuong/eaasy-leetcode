class Solution:
    def myPow(self, x: float, n: int) -> float:
        if n < 0:
            x = 1 / x
            n = -n
        res = 1.0
        while n:
            if n & 1:
                res *= x  # this bit of the exponent is set: this power of x belongs in the result
            x *= x  # x, x^2, x^4, x^8, ...
            n >>= 1
        return res

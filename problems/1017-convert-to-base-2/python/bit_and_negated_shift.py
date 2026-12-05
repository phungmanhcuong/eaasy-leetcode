class Solution:
    def baseNeg2(self, n: int) -> str:
        if n == 0:
            return "0"
        digits = []
        while n != 0:
            digits.append(str(n & 1))  # the lowest digit is the parity, as in base 2
            n = -(n >> 1)  # (n - digit) / -2
        return "".join(reversed(digits))

class Solution:
    def superPow(self, a: int, b: List[int]) -> int:
        mod = 1337  # = 7 * 191, square-free
        phi = 1140  # (7 - 1) * (191 - 1)
        e = 0
        for digit in b:
            e = (e * 10 + digit) % phi  # the exponent modulo phi, digit by digit
        if not any(b):
            return 1  # a^0
        # for a square-free modulus, a^k = a^(k mod phi + phi) for every k >= 1, coprime or not
        return pow(a, e + phi, mod)

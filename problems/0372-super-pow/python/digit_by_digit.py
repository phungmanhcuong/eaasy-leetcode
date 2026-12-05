class Solution:
    def superPow(self, a: int, b: List[int]) -> int:
        mod = 1337
        res = 1
        for digit in b:
            # a^(10 * e + digit) = (a^e)^10 * a^digit
            res = pow(res, 10, mod) * pow(a, digit, mod) % mod
        return res

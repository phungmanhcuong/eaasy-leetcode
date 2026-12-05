class Solution:
    def judgeSquareSum(self, c: int) -> bool:
        p = 2
        while p * p <= c:
            if c % p == 0:
                exponent = 0
                while c % p == 0:
                    c //= p
                    exponent += 1
                if p % 4 == 3 and exponent % 2 == 1:
                    return False  # a prime 4k + 3 to an odd power
            p += 1
        return c % 4 != 3  # what is left is 1 or a single prime

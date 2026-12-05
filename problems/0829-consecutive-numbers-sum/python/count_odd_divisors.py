class Solution:
    def consecutiveNumbersSum(self, n: int) -> int:
        while n % 2 == 0:
            n //= 2  # factors of two do not matter
        divisors = 1
        p = 3
        while p * p <= n:
            exponent = 0
            while n % p == 0:
                n //= p
                exponent += 1
            divisors *= exponent + 1
            p += 2
        if n > 1:
            divisors *= 2  # one remaining prime factor
        return divisors

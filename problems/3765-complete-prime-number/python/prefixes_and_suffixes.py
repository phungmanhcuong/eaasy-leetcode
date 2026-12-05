class Solution:
    def completePrime(self, num: int) -> bool:
        def is_prime(v: int) -> bool:
            return v >= 2 and all(v % d for d in range(2, isqrt(v) + 1))

        s = str(num)
        return all(is_prime(int(s[:i])) and is_prime(int(s[-i:])) for i in range(1, len(s) + 1))

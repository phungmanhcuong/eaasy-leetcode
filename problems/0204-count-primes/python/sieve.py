class Solution:
    def countPrimes(self, n: int) -> int:
        if n < 3:
            return 0
        prime = bytearray([1]) * n
        prime[0] = prime[1] = 0
        for p in range(2, isqrt(n - 1) + 1):  # a composite below n has a factor at most sqrt(n - 1)
            if prime[p]:
                # multiples below p * p were crossed out by smaller primes; slice assignment runs in C
                prime[p * p::p] = bytearray(len(range(p * p, n, p)))
        return sum(prime)

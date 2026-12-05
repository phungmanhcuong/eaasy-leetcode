class Solution:
    def numPrimeArrangements(self, n: int) -> int:
        composite = [False] * (n + 1)
        primes = 0
        for i in range(2, n + 1):
            if not composite[i]:
                primes += 1
                for j in range(2 * i, n + 1, i):
                    composite[j] = True
        # the primes on the prime indices, the other numbers on the other indices: independent choices
        return math.factorial(primes) * math.factorial(n - primes) % 1_000_000_007

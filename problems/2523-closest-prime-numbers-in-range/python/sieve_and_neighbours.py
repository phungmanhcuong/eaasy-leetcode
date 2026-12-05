class Solution:
    def closestPrimes(self, left: int, right: int) -> List[int]:
        is_prime = [True] * (right + 1)
        is_prime[0] = False
        if right >= 1:
            is_prime[1] = False
        for i in range(2, isqrt(right) + 1):
            if is_prime[i]:
                is_prime[i * i :: i] = [False] * len(range(i * i, right + 1, i))
        primes = [x for x in range(left, right + 1) if is_prime[x]]
        best = [-1, -1]
        for a, b in zip(primes, primes[1:]):
            if best[0] == -1 or b - a < best[1] - best[0]:  # strictly closer: ties keep the earlier pair
                best = [a, b]
        return best

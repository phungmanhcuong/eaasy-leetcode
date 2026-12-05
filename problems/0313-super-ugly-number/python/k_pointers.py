class Solution:
    def nthSuperUglyNumber(self, n: int, primes: List[int]) -> int:
        k = len(primes)
        ugly = [1] * n
        idx = [0] * k  # ugly[idx[j]] * primes[j] is the next candidate of prime j
        cand = primes[:]  # the current candidate of each prime
        for i in range(1, n):
            nxt = min(cand)
            ugly[i] = nxt
            for j in range(k):
                if cand[j] == nxt:  # advance every prime that produced this value: no duplicates
                    idx[j] += 1
                    cand[j] = ugly[idx[j]] * primes[j]
        return ugly[n - 1]

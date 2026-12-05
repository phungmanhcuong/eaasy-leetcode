class Solution:
    def divisibleGame(self, nums: List[int]) -> int:
        primes = set()
        for x in nums:
            v, p = x, 2
            while p * p <= v:
                if v % p == 0:
                    primes.add(p)
                    while v % p == 0:
                        v //= p
                p += 1
            if v > 1:
                primes.add(v)
        p = 2
        while not (all(p % d for d in range(2, isqrt(p) + 1)) and p not in primes):
            p += 1
        primes.add(p)  # the smallest prime dividing no number: every number goes to Bob
        best_diff, best_k = -inf, 0
        for p in sorted(primes):  # increasing, so the first best is the smallest
            cur, best = 0, -inf
            for x in nums:
                cur = max(cur, 0) + (x if x % p == 0 else -x)  # Kadane
                best = max(best, cur)
            if best > best_diff:
                best_diff, best_k = best, p
        return best_diff * best_k % (10**9 + 7)

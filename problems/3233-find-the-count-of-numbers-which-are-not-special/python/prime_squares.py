class Solution:
    def nonSpecialCount(self, l: int, r: int) -> int:
        limit = isqrt(r)
        prime = [False, False] + [True] * (limit - 1)
        for i in range(2, isqrt(limit) + 1):
            if prime[i]:
                prime[i * i:: i] = [False] * len(prime[i * i:: i])
        # the square of a prime has exactly 2 proper divisors: 1 and p
        special = sum(1 for p in range(2, limit + 1) if prime[p] and l <= p * p <= r)
        return (r - l + 1) - special

class Solution:
    def largestPrime(self, n: int) -> int:
        if n < 2:
            return 0
        prime = [False, False] + [True] * (n - 1)
        for i in range(2, isqrt(n) + 1):
            if prime[i]:
                prime[i * i::i] = [False] * len(prime[i * i::i])
        best = total = 0
        for p in range(2, n + 1):
            if prime[p]:
                total += p  # 2 + 3 + 5 + ... up to p
                if total > n:
                    break
                if prime[total]:
                    best = total  # the running sum is itself prime
        return best

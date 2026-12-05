class Solution:
    def findPrimePairs(self, n: int) -> List[List[int]]:
        prime = [False, False] + [True] * (n - 1)
        for i in range(2, isqrt(n) + 1):
            if prime[i]:
                prime[i * i:: i] = [False] * len(prime[i * i:: i])
        return [[x, n - x] for x in range(2, n // 2 + 1) if prime[x] and prime[n - x]]  # x <= y

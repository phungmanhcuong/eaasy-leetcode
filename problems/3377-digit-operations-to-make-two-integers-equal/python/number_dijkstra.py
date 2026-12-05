class Solution:
    def minOperations(self, n: int, m: int) -> int:
        limit = 10 ** len(str(n))  # numbers stay below 10^digits
        prime = [False, False] + [True] * (limit - 2)
        for i in range(2, isqrt(limit - 1) + 1):
            if prime[i]:
                prime[i * i:: i] = [False] * len(prime[i * i:: i])
        if prime[n] or prime[m]:
            return -1  # n or m is prime
        best = [inf] * limit
        best[n] = n  # the starting value counts too
        heap = [(n, n)]
        while heap:
            cost, v = heapq.heappop(heap)
            if cost > best[v]:
                continue
            if v == m:
                return cost
            p = 1
            while p < limit:  # each digit position
                d = v // p % 10
                for step in (-1, 1):
                    if (step == -1 and d == 0) or (step == 1 and d == 9):
                        continue
                    u = v + step * p
                    if not prime[u] and cost + u < best[u]:  # never step onto a prime
                        best[u] = cost + u
                        heapq.heappush(heap, (best[u], u))
                p *= 10
        return -1

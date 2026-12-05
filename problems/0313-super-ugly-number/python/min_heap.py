class Solution:
    def nthSuperUglyNumber(self, n: int, primes: List[int]) -> int:
        ugly = [1] * n
        # entries (candidate value, prime, index into ugly): candidate = ugly[index] * prime
        heap = [(p, p, 0) for p in primes]
        heapify(heap)
        for i in range(1, n):
            ugly[i] = heap[0][0]
            while heap[0][0] == ugly[i]:  # pop every entry with this value (duplicates across primes)
                _, p, idx = heap[0]
                heapreplace(heap, (ugly[idx + 1] * p, p, idx + 1))  # that prime's next candidate
        return ugly[n - 1]

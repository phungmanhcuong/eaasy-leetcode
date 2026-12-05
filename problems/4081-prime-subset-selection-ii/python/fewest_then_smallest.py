class Solution:
    def maxPrimeSubset(self, n: int, s: int) -> List[int]:
        primes = [p for p in range(2, n + 1) if all(p % d for d in range(2, isqrt(p) + 1))]
        m = len(primes)
        fewest = [[inf] * (s + 1) for _ in range(m + 1)]  # using primes[i:], exact sum t
        fewest[m][0] = 0
        for i in range(m - 1, -1, -1):
            p, nxt, cur = primes[i], fewest[i + 1], fewest[i]
            for t in range(s + 1):
                cur[t] = nxt[t]  # skip p
                if t >= p and nxt[t - p] + 1 < cur[t]:
                    cur[t] = nxt[t - p] + 1  # take p
        target = next((t for t in range(s, 0, -1) if fewest[0][t] < inf), 0)  # the largest sum we can make
        res, left = [], target
        for i, p in enumerate(primes):
            if left == 0:
                break
            if p <= left and fewest[i + 1][left - p] == fewest[i][left] - 1:
                res.append(p)  # taking the smaller prime keeps the list smallest
                left -= p
        return res

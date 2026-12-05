class Solution:
    def maxPrimes(self, n: int, s: int) -> List[int]:
        is_prime = [True] * (n + 1)
        res, total = [], 0
        for p in range(2, n + 1):
            if not is_prime[p]:
                continue
            if total + p > s:
                break  # every later prime is bigger, so none fits
            total += p
            res.append(p)
            for q in range(p * p, n + 1, p):
                is_prime[q] = False
        return res

class Solution:
    def maxScore(self, nums: List[int], maxVal: int) -> int:
        n = len(nums)
        top = max(maxVal, max(nums))
        freq = [0] * (top + 1)
        for x in nums:
            freq[x] += 1
        divisible = [0] * (top + 1)  # elements divisible by d
        for d in range(1, top + 1):
            divisible[d] = sum(freq[d::d])
        mu = [1] * (top + 1)  # Mobius function by a simple sieve
        is_prime = [True] * (top + 1)
        for p in range(2, top + 1):
            if is_prime[p]:
                for m in range(p, top + 1, p):
                    if m > p:
                        is_prime[m] = False
                    mu[m] = -mu[m]
                for m in range(p * p, top + 1, p * p):
                    mu[m] = 0  # a squared prime
        coprime = [0] * (top + 1)  # elements with gcd(element, v) = 1
        for d in range(1, top + 1):
            if mu[d] and divisible[d]:
                add = mu[d] * divisible[d]
                for v in range(d, top + 1, d):
                    coprime[v] += add
        best = max(x - (n - coprime[x] - (1 if x > 1 else 0)) for x in nums)  # keep x where it is
        for v in range(1, maxVal + 1):  # change one element to v
            clash = n - coprime[v]
            best = max(best, v - 1 - (clash - 1 if clash > 0 else 0))  # change a clashing element itself, if any
        return best

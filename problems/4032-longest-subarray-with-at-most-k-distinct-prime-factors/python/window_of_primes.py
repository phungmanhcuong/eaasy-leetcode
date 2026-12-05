class Solution:
    def longestSubarray(self, nums: List[int], k: int) -> int:
        top = max(nums)
        spf = list(range(top + 1))  # smallest prime factor
        for i in range(2, isqrt(top) + 1):
            if spf[i] == i:
                for j in range(i * i, top + 1, i):
                    if spf[j] == j:
                        spf[j] = i

        def factors(v: int) -> List[int]:
            ps = []
            while v > 1:
                p = spf[v]
                ps.append(p)
                while v % p == 0:
                    v //= p
            return ps

        primes = [factors(x) for x in nums]
        count = Counter()  # numbers in the window having this prime
        best = left = 0
        for right, ps in enumerate(primes):
            for p in ps:
                count[p] += 1
            while len(count) > k and left <= right:  # too many primes: shrink
                for p in primes[left]:
                    count[p] -= 1
                    if count[p] == 0:
                        del count[p]
                left += 1
            best = max(best, right - left + 1)
        return best

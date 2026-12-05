class Solution:
    def idealArrays(self, n: int, maxValue: int) -> int:
        mod = 1_000_000_007
        total = 0
        for v in range(1, maxValue + 1):
            ways, x, p = 1, v, 2
            while p * p <= x:
                e = 0
                while x % p == 0:
                    x //= p
                    e += 1
                if e:
                    ways = ways * comb(n - 1 + e, e) % mod  # spread the e factors of p over the n positions
                p += 1
            if x > 1:
                ways = ways * n % mod  # a prime that appears once: C(n, 1) = n
            total = (total + ways) % mod
        return total

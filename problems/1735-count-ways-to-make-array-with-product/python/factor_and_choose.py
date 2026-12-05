class Solution:
    def waysToFillArray(self, queries: List[List[int]]) -> List[int]:
        mod = 1_000_000_007
        res = []
        for n, k in queries:
            ways = 1
            p = 2
            while p * p <= k:
                e = 0
                while k % p == 0:
                    k //= p
                    e += 1
                ways = ways * comb(e + n - 1, n - 1) % mod  # spread e copies of p over n places
                p += 1
            if k > 1:
                ways = ways * n % mod  # one prime left with exponent 1: n places
            res.append(ways)
        return res

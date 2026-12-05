class Solution:
    def countGoodArrays(self, n: int, m: int, k: int) -> int:
        mod = 10**9 + 7
        fact = [1] * n
        for i in range(1, n):
            fact[i] = fact[i - 1] * i % mod
        choose = fact[n - 1] * pow(fact[k], mod - 2, mod) * pow(fact[n - 1 - k], mod - 2, mod) % mod
        return choose * m * pow(m - 1, n - 1 - k, mod) % mod  # first value, then each change

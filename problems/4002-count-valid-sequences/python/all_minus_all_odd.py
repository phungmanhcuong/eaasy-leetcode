class Solution:
    def countValidSequences(self, n: int, k: int) -> int:
        mod = 10**9 + 7
        fact = [1] * (n + 1)
        for i in range(1, n + 1):
            fact[i] = fact[i - 1] * i % mod

        def choose(a: int, b: int) -> int:
            if b < 0 or b > a:
                return 0
            return fact[a] * pow(fact[b] * fact[a - b] % mod, mod - 2, mod) % mod

        every = choose(n - 1, k - 1)  # every split of n into k positive parts
        all_odd = choose((n - k) // 2 + k - 1, k - 1) if (n - k) % 2 == 0 else 0  # every part odd
        return (every - all_odd) % mod

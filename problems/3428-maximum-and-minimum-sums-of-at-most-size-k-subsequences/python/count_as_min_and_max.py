class Solution:
    def minMaxSums(self, nums: List[int], k: int) -> int:
        mod = 10**9 + 7
        n = len(nums)
        a = sorted(nums)
        fact = [1] * (n + 1)
        for i in range(1, n + 1):
            fact[i] = fact[i - 1] * i % mod
        inv = [1] * (n + 1)
        inv[n] = pow(fact[n], mod - 2, mod)
        for i in range(n, 0, -1):
            inv[i - 1] = inv[i] * i % mod

        def up_to(m: int) -> int:
            """Ways to pick at most k - 1 of m numbers."""
            return sum(fact[m] * inv[j] * inv[m - j] for j in range(min(k - 1, m) + 1)) % mod

        return sum(x * (up_to(i) + up_to(n - 1 - i)) for i, x in enumerate(a)) % mod  # as max + as min

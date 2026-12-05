class Solution:
    def numberOfSequence(self, n: int, sick: List[int]) -> int:
        mod = 1_000_000_007
        fact = [1] * (n + 1)
        for i in range(1, n + 1):
            fact[i] = fact[i - 1] * i % mod
        gaps = [sick[0]] + [b - a - 1 for a, b in zip(sick, sick[1:])] + [n - 1 - sick[-1]]
        ways = fact[n - len(sick)]  # any mix of all healthy children...
        for i, g in enumerate(gaps):
            ways = ways * pow(fact[g], mod - 2, mod) % mod  # ...but each gap's own order is fixed below
            if 0 < i < len(gaps) - 1 and g > 0:
                ways = ways * pow(2, g - 1, mod) % mod  # an inner gap grows from either end
        return ways

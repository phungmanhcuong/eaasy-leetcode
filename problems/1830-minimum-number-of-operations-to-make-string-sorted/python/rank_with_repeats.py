class Solution:
    def makeStringSorted(self, s: str) -> int:
        mod = 1_000_000_007
        n = len(s)
        fact = [1] * (n + 1)
        for i in range(1, n + 1):
            fact[i] = fact[i - 1] * i % mod
        inv_fact = [pow(f, mod - 2, mod) for f in fact]
        count = Counter(s)
        rank = 0
        for i, ch in enumerate(s):  # fix the letters one position at a time
            rest = n - i - 1
            for smaller in sorted(c for c in count if c < ch and count[c]):  # put a smaller letter here instead
                count[smaller] -= 1
                ways = fact[rest]  # arrangements of the remaining letters
                for x in count.values():
                    ways = ways * inv_fact[x] % mod  # equal letters are not told apart
                rank = (rank + ways) % mod
                count[smaller] += 1
            count[ch] -= 1
        return rank

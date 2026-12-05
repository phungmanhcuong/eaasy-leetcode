class Solution:
    def countAnagrams(self, s: str) -> int:
        mod = 1_000_000_007
        result = 1
        for w in s.split():
            ways = factorial_mod = 1
            for i in range(1, len(w) + 1):
                factorial_mod = factorial_mod * i % mod
            ways = factorial_mod  # all orders of the letters...
            for c in Counter(w).values():
                f = 1
                for i in range(1, c + 1):
                    f = f * i % mod
                ways = ways * pow(f, mod - 2, mod) % mod  # ...divided by the orders of equal letters
            result = result * ways % mod
        return result

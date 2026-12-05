class Solution:
    def stringCount(self, n: int) -> int:
        mod = 1_000_000_007

        def p(base: int, exp: int) -> int:
            return pow(base, exp, mod)

        # A: no 'l'   B: fewer than two 'e'   C: no 't'
        a = c = p(25, n)
        b = p(25, n) + n * p(25, n - 1)  # zero 'e' or exactly one 'e'
        ab = bc = p(24, n) + n * p(24, n - 1)
        ac = p(24, n)
        abc = p(23, n) + n * p(23, n - 1)
        bad = a + b + c - ab - ac - bc + abc
        return (p(26, n) - bad) % mod

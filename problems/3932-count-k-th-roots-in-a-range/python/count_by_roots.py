class Solution:
    def countKthRoots(self, l: int, r: int, k: int) -> int:
        def powers_up_to(v: int) -> int:
            """How many y in [0, v] are k-th powers: 0, 1, ..., root(v)."""
            if v < 0:
                return 0
            x = int(round(v ** (1.0 / k)))  # a guess; fix it with exact checks
            while x > 0 and x ** k > v:
                x -= 1
            while (x + 1) ** k <= v:
                x += 1
            return x + 1

        return powers_up_to(r) - powers_up_to(l - 1)

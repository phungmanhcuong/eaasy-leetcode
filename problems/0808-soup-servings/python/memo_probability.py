class Solution:
    def soupServings(self, n: int) -> float:
        if n >= 4800:
            return 1.0  # the answer is within 10^-5 of 1 from here on
        units = (n + 24) // 25  # 25 ml units, rounded up: a partial unit behaves like a full one

        @cache
        def prob(a: int, b: int) -> float:
            """P(A empties first) + half of P(both empty together), with a and b units left."""
            if a <= 0 and b <= 0:
                return 0.5
            if a <= 0:
                return 1.0
            if b <= 0:
                return 0.0
            # the four servings in units: (4, 0), (3, 1), (2, 2), (1, 3)
            return 0.25 * (prob(a - 4, b) + prob(a - 3, b - 1) + prob(a - 2, b - 2) + prob(a - 1, b - 3))

        return prob(units, units)

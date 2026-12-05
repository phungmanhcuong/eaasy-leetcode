class Solution:
    def commonFactors(self, a: int, b: int) -> int:
        g = gcd(a, b)  # common factors are exactly the divisors of the gcd
        return sum(1 for d in range(1, g + 1) if g % d == 0)

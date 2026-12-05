class Solution:
    def hasGroupsSizeX(self, deck: List[int]) -> bool:
        g = 0  # gcd(0, c) = c
        for c in Counter(deck).values():
            g = gcd(g, c)
        return g >= 2  # any divisor >= 2 of the gcd is a valid group size

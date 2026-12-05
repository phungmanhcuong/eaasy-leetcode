class Solution:
    def mirrorReflection(self, p: int, q: int) -> int:
        g = gcd(p, q)
        m = q // g  # room heights travelled (in units of p) when a corner is first reached: m * p = k * q
        k = p // g  # number of wall-to-wall crossings
        if k % 2 == 0:
            return 2  # an even number of crossings ends on the left wall: only receptor 2 is there
        return 0 if m % 2 == 0 else 1  # on the right wall: bottom (even height) or top (odd height)

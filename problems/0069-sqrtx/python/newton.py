class Solution:
    def mySqrt(self, x: int) -> int:
        if x < 2:
            return x
        r = x  # start above the root; the sequence then only decreases
        while r * r > x:
            r = (r + x // r) // 2  # the average of r and x // r
        return r

class Solution:
    def validDigit(self, n: int, x: int) -> bool:
        s, d = str(n), str(x)
        return d in s and s[0] != d  # has x, but does not start with it

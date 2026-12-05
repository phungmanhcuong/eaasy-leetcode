class Solution:
    def minFlips(self, a: int, b: int, c: int) -> int:
        flips = 0
        while a or b or c:
            x, y, z = a & 1, b & 1, c & 1
            if z:
                flips += x == 0 and y == 0  # turn one of them on
            else:
                flips += x + y  # every 1 must be turned off
            a, b, c = a >> 1, b >> 1, c >> 1
        return flips

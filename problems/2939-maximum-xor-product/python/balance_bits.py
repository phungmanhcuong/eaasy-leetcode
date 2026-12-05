class Solution:
    def maximumXorProduct(self, a: int, b: int, n: int) -> int:
        mask = (1 << n) - 1
        x, y = a & ~mask, b & ~mask  # bits from n upwards stay as they are
        for i in range(n - 1, -1, -1):
            bit = 1 << i
            if (a & bit) == (b & bit):
                x |= bit  # both can be 1 at the same time
                y |= bit
            elif x < y:
                x |= bit  # exactly one gets the 1: give it to the smaller one
            else:
                y |= bit
        return x * y % 1_000_000_007

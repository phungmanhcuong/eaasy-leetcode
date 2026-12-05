class Solution:
    def smallestNumber(self, n: int, t: int) -> int:
        from math import prod

        x = n
        while prod(map(int, str(x))) % t:
            x += 1  # a 0 digit makes the product 0, which always works
        return x

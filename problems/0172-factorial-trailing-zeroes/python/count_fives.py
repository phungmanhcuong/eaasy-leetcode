class Solution:
    def trailingZeroes(self, n: int) -> int:
        count = 0
        while n > 0:
            n //= 5  # multiples of 5, then of 25, then of 125, ...
            count += n
        return count

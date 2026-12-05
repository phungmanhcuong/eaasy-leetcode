class Solution:
    def trailingZeroes(self, n: int) -> int:
        count = 0
        for m in range(5, n + 1, 5):
            while m % 5 == 0:
                count += 1  # one factor 5 of m
                m //= 5
        return count

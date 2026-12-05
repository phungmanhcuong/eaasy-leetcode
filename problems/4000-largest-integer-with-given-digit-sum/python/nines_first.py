class Solution:
    def largestInteger(self, n: int, s: int) -> int:
        if s > 9 * n:
            return -1  # even all nines are not enough
        value = 0
        for _ in range(n):
            d = min(9, s)  # the biggest digit that still fits, as early as possible
            value = value * 10 + d
            s -= d
        return value

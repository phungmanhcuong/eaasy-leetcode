class Solution:
    def minimumNumbers(self, num: int, k: int) -> int:
        if num == 0:
            return 0  # the empty set adds up to 0
        for c in range(1, 11):  # last digits of c * k repeat after 10 steps
            if c * k <= num and (num - c * k) % 10 == 0:
                return c  # c numbers ending in k; the rest is added in tens
        return -1

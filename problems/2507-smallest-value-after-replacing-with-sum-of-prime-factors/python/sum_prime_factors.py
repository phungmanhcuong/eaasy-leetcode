class Solution:
    def smallestValue(self, n: int) -> int:
        while True:
            total, x, p = 0, n, 2
            while p * p <= x:
                while x % p == 0:
                    total += p  # each prime factor counts as often as it divides n
                    x //= p
                p += 1
            if x > 1:
                total += x
            if total == n:
                return n  # nothing changes any more
            n = total

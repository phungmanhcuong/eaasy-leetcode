class Solution:
    def isUgly(self, n: int) -> bool:
        if n <= 0:
            return False  # ugly numbers are positive
        for p in (2, 3, 5):
            while n % p == 0:
                n //= p  # remove every factor p
        return n == 1  # anything left has a prime factor other than 2, 3, 5

class Solution:
    def countPrimes(self, n: int) -> int:
        def is_prime(x: int) -> bool:
            d = 2
            while d * d <= x:  # a composite number has a factor at most its square root
                if x % d == 0:
                    return False
                d += 1
            return True

        return sum(1 for x in range(2, n) if is_prime(x))

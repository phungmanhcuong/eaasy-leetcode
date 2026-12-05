class Solution:
    def sumOfLargestPrimes(self, s: str) -> int:
        def is_prime(v: int) -> bool:
            if v < 2:
                return False
            d = 2
            while d * d <= v:
                if v % d == 0:
                    return False
                d += 1
            return True

        nums = {int(s[i:j]) for i in range(len(s)) for j in range(i + 1, len(s) + 1)}  # leading zeros drop
        return sum(sorted((v for v in nums if is_prime(v)), reverse=True)[:3])  # the three largest

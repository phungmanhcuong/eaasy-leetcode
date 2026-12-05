class Solution:
    def gcdOfOddEvenSums(self, n: int) -> int:
        return n  # gcd(n * n, n * (n + 1)) = n * gcd(n, n + 1) = n

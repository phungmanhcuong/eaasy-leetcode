class Solution:
    def maxNiceDivisors(self, primeFactors: int) -> int:
        mod = 1_000_000_007
        n = primeFactors
        if n <= 3:
            return n  # too small to split usefully
        if n % 3 == 0:
            return pow(3, n // 3, mod)
        if n % 3 == 1:
            return pow(3, n // 3 - 1, mod) * 4 % mod  # 3 + 1 is worse than 2 + 2
        return pow(3, n // 3, mod) * 2 % mod

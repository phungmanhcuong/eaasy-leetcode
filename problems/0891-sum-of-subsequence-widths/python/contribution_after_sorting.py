class Solution:
    def sumSubseqWidths(self, nums: List[int]) -> int:
        mod = 1_000_000_007
        a = sorted(nums)
        n = len(a)
        pow2 = [1] * n  # pow2[i] = 2^i modulo the prime
        for i in range(1, n):
            pow2[i] = pow2[i - 1] * 2 % mod
        # a[i] is the maximum of 2^i subsequences and the minimum of 2^(n-1-i)
        return sum(x * (pow2[i] - pow2[n - 1 - i]) for i, x in enumerate(a)) % mod

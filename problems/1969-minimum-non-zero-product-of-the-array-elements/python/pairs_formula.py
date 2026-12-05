class Solution:
    def minNonZeroProduct(self, p: int) -> int:
        mod = 1_000_000_007
        top = (1 << p) - 1  # the largest number, which stays as it is
        pairs = (1 << (p - 1)) - 1  # pairs that become (1, top - 1)
        return top % mod * pow(top - 1, pairs, mod) % mod

class Solution:
    def numberOfSets(self, n: int, k: int) -> int:
        return comb(n + k - 1, 2 * k) % 1_000_000_007  # choose 2k points out of n + k - 1

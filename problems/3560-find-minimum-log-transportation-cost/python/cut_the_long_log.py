class Solution:
    def minCuttingCost(self, n: int, m: int, k: int) -> int:
        return sum(k * (length - k) for length in (n, m) if length > k)  # one cut: k and the rest

class Solution:
    def minCost(self, n: int) -> int:
        return n * (n - 1) // 2  # every pair of ones is separated exactly once

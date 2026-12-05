class Solution:
    def climbStairs(self, n: int, costs: List[int]) -> int:
        best = [0] + [inf] * n  # best[i]: cheapest way to stand on step i
        for i in range(1, n + 1):
            best[i] = min(best[i - j] + costs[i - 1] + j * j for j in range(1, min(3, i) + 1))
        return best[n]

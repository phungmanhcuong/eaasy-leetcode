class Solution:
    def maximumHappinessSum(self, happiness: List[int], k: int) -> int:
        h = sorted(happiness, reverse=True)
        return sum(max(0, h[i] - i) for i in range(k))  # the i-th pick has lost i points
